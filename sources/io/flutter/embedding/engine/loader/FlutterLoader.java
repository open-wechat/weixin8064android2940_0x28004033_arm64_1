package io.flutter.embedding.engine.loader;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import io.flutter.FlutterInjector;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.util.PathUtils;
import io.flutter.util.TraceSection;
import io.flutter.view.VsyncWaiter;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes11.dex */
public class FlutterLoader {
    static final String AOT_SHARED_LIBRARY_NAME = "aot-shared-library-name";
    static final String AOT_VMSERVICE_SHARED_LIBRARY_NAME = "aot-vmservice-shared-library-name";
    static final String AUTOMATICALLY_REGISTER_PLUGINS_KEY = "automatically-register-plugins";
    public static String CPU_ABI = null;
    private static final String DEFAULT_KERNEL_BLOB = "kernel_blob.bin";
    private static final String DEFAULT_LIBRARY = "libflutter.so";
    private static final String ENABLE_IMPELLER_META_DATA_KEY = "io.flutter.embedding.android.EnableImpeller";
    private static final String ENABLE_VULKAN_VALIDATION_META_DATA_KEY = "io.flutter.embedding.android.EnableVulkanValidation";
    static final String FLUTTER_ASSETS_DIR_KEY = "flutter-assets-dir";
    private static final String IMPELLER_BACKEND_META_DATA_KEY = "io.flutter.embedding.android.ImpellerBackend";
    private static final String IMPELLER_OPENGL_GPU_TRACING_DATA_KEY = "io.flutter.embedding.android.EnableOpenGLGPUTracing";
    private static final String IMPELLER_VULKAN_GPU_TRACING_DATA_KEY = "io.flutter.embedding.android.EnableVulkanGPUTracing";
    static final String ISOLATE_SNAPSHOT_DATA_KEY = "isolate-snapshot-data";
    private static final String LEAK_VM_META_DATA_KEY = "io.flutter.embedding.android.LeakVM";
    private static final String OLD_GEN_HEAP_SIZE_META_DATA_KEY = "io.flutter.embedding.android.OldGenHeapSize";
    static final String SNAPSHOT_ASSET_PATH_KEY = "snapshot-asset-path";
    private static final String TAG = "FlutterLoader";
    private static final String VMSERVICE_SNAPSHOT_LIBRARY = "libvmservice_snapshot.so";
    static final String VM_SNAPSHOT_DATA_KEY = "vm-snapshot-data";
    private static FlutterLoader instance;
    private ExecutorService executorService;
    private FlutterApplicationInfo flutterApplicationInfo;
    private FlutterJNI flutterJNI;
    Future<InitResult> initResultFuture;
    private long initStartTimestampMillis;
    private boolean initialized;
    private Settings settings;

    /* renamed from: io.flutter.embedding.engine.loader.FlutterLoader$1, reason: invalid class name */
    public class AnonymousClass1 implements Callable<InitResult> {
        final /* synthetic */ Context val$appContext;

        public AnonymousClass1(Context context) {
            this.val$appContext = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$call$0(Context context) {
            FlutterLoader.this.flutterJNI.prefetchDefaultFontManager(PathUtils.getCacheDirectory(context));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public InitResult call() {
            TraceSection traceSectionScoped = TraceSection.scoped("FlutterLoader initTask");
            try {
                FlutterLoader.getCPUAbi();
                ResourceExtractor resourceExtractorInitResources = FlutterLoader.this.initResources(this.val$appContext);
                try {
                    FlutterLoader.this.flutterJNI.loadLibrary();
                    FlutterLoader.this.flutterJNI.updateRefreshRate();
                    ExecutorService executorService = FlutterLoader.this.executorService;
                    final Context context = this.val$appContext;
                    executorService.execute(new Runnable() { // from class: io.flutter.embedding.engine.loader.FlutterLoader$1$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f271295d.lambda$call$0(context);
                        }
                    });
                    if (resourceExtractorInitResources != null) {
                        resourceExtractorInitResources.waitForCompletion();
                    }
                    InitResult initResult = new InitResult(PathUtils.getFilesDir(this.val$appContext), PathUtils.getCacheDirectory(this.val$appContext), PathUtils.getDataDirectory(this.val$appContext), null);
                    if (traceSectionScoped != null) {
                        traceSectionScoped.close();
                    }
                    return initResult;
                } catch (UnsatisfiedLinkError e16) {
                    if (!e16.toString().contains("couldn't find \"libflutter.so\"") && !e16.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                        throw e16;
                    }
                    String property = System.getProperty("os.arch");
                    File file = new File(FlutterLoader.this.flutterApplicationInfo.nativeLibraryDir);
                    throw new UnsupportedOperationException("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: " + property + ", and the native libraries directory (with path " + file.getAbsolutePath() + ") contains the following files: " + Arrays.toString(file.list()), e16);
                }
            } catch (Throwable th6) {
                if (traceSectionScoped != null) {
                    try {
                        traceSectionScoped.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
    }

    public static class InitResult {
        final String appStoragePath;
        final String dataDirPath;
        final String engineCachesPath;

        public /* synthetic */ InitResult(String str, String str2, String str3, AnonymousClass1 anonymousClass1) {
            this(str, str2, str3);
        }

        private InitResult(String str, String str2, String str3) {
            this.appStoragePath = str;
            this.engineCachesPath = str2;
            this.dataDirPath = str3;
        }
    }

    public static class Settings {
        private String logTag;

        public String getLogTag() {
            return this.logTag;
        }

        public void setLogTag(String str) {
            this.logTag = str;
        }
    }

    public FlutterLoader() {
        this(FlutterInjector.instance().getFlutterJNIFactory().provideFlutterJNI());
    }

    private String fullAssetPathFrom(String str) {
        return this.flutterApplicationInfo.flutterAssetsDir + File.separator + str;
    }

    public static void getCPUAbi() {
        int i16 = 0;
        int i17 = 0;
        boolean z16 = false;
        boolean z17 = false;
        while (true) {
            String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
            if (i17 >= strArr.length) {
                break;
            }
            String str = strArr[i17];
            if ("armeabi".equalsIgnoreCase(str)) {
                z16 = true;
            } else if ("armeabi-v7a".equalsIgnoreCase(str)) {
                z17 = true;
            } else if (!"x86".equalsIgnoreCase(str)) {
                "mips".equalsIgnoreCase(str);
            }
            i17++;
        }
        boolean z18 = false;
        while (true) {
            String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
            if (i16 >= strArr2.length) {
                break;
            }
            String str2 = strArr2[i16];
            if ("arm64-v8a".equalsIgnoreCase(str2)) {
                z18 = true;
            } else if (!"x86_64".equalsIgnoreCase(str2)) {
                "mips64".equalsIgnoreCase(str2);
            }
            i16++;
        }
        if (z18) {
            CPU_ABI = "arm64-v8a";
        } else if (z16 || z17) {
            CPU_ABI = "armeabi-v7a";
        } else {
            CPU_ABI = "x86_64";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ResourceExtractor initResources(Context context) {
        ResourceExtractor resourceExtractor = new ResourceExtractor(PathUtils.getDataDirectory(context), context.getPackageName(), context.getPackageManager(), context.getResources().getAssets());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(CPU_ABI);
        String str = File.separator;
        sb6.append(str);
        sb6.append(this.flutterApplicationInfo.vmSnapshotData);
        resourceExtractor.addResource(fullAssetPathFrom(sb6.toString())).addResource(fullAssetPathFrom(CPU_ABI + str + this.flutterApplicationInfo.isolateSnapshotData));
        resourceExtractor.start();
        return resourceExtractor;
    }

    private static boolean isLeakVM(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        return bundle.getBoolean(LEAK_VM_META_DATA_KEY, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$ensureInitializationCompleteAsync$1(Runnable runnable) {
        FlutterJNI.nativeAfterInit();
        Log.i(TAG, "ensureInitializationCompleteAsync afterInit finished");
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureInitializationCompleteAsync$2(Context context, String[] strArr, final Runnable runnable) throws ExecutionException, InterruptedException {
        try {
            this.initResultFuture.get();
            ensureInitializationComplete(context.getApplicationContext(), strArr, false);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.flutter.embedding.engine.loader.FlutterLoader$$a
                @Override // java.lang.Runnable
                public final void run() {
                    FlutterLoader.lambda$ensureInitializationCompleteAsync$1(runnable);
                }
            });
        } catch (Exception e16) {
            Log.e(TAG, "Flutter initialization failed.", e16);
            throw new RuntimeException(e16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startInitialization$0(Context context) {
        Log.i(TAG, "startInitialization, start init VsyncWaiter");
        VsyncWaiter.getInstance((DisplayManager) context.getSystemService("display"), this.flutterJNI).init();
        Log.i(TAG, "startInitialization, finish init VsyncWaiter");
    }

    public boolean automaticallyRegisterPlugins() {
        return this.flutterApplicationInfo.automaticallyRegisterPlugins;
    }

    public void ensureInitializationComplete(Context context, String[] strArr) {
        ensureInitializationComplete(context, strArr, true);
    }

    public void ensureInitializationCompleteAsync(final Context context, final String[] strArr, Handler handler, final Runnable runnable) {
        if (this.settings == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        if (this.initialized) {
            handler.post(runnable);
        } else {
            this.executorService.execute(new Runnable() { // from class: io.flutter.embedding.engine.loader.FlutterLoader$$b
                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    this.f271289d.lambda$ensureInitializationCompleteAsync$2(context, strArr, runnable);
                }
            });
        }
    }

    public String findAppBundlePath() {
        return this.flutterApplicationInfo.flutterAssetsDir;
    }

    public String getLookupKeyForAsset(String str) {
        return fullAssetPathFrom(str);
    }

    public boolean initialized() {
        return this.initialized;
    }

    public void startInitialization(Context context) {
        startInitialization(context, new Settings(), true);
    }

    public void startInitializationAsync(Context context) {
        startInitialization(context, new Settings(), false);
    }

    public FlutterLoader(FlutterJNI flutterJNI) {
        this(flutterJNI, FlutterInjector.instance().executorService());
    }

    public void ensureInitializationComplete(Context context, String[] strArr, boolean z16) {
        String str;
        TraceSection traceSection;
        InitResult initResult;
        if (this.initialized) {
            return;
        }
        if (z16) {
            str = "--leak-vm=";
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
            }
        } else {
            str = "--leak-vm=";
        }
        if (this.settings == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        try {
            TraceSection traceSectionScoped = TraceSection.scoped("FlutterLoader#ensureInitializationComplete");
            try {
                initResult = this.initResultFuture.get();
                traceSection = traceSectionScoped;
            } catch (Throwable th6) {
                th = th6;
                traceSection = traceSectionScoped;
            }
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                StringBuilder sb6 = new StringBuilder("--icu-native-lib-path=");
                sb6.append(this.flutterApplicationInfo.nativeLibraryDir);
                String str2 = File.separator;
                sb6.append(str2);
                sb6.append(DEFAULT_LIBRARY);
                arrayList.add(sb6.toString());
                if (strArr != null) {
                    Collections.addAll(arrayList, strArr);
                }
                String str3 = initResult.dataDirPath + str2 + this.flutterApplicationInfo.flutterAssetsDir + str2 + CPU_ABI;
                String str4 = str3 + str2 + this.flutterApplicationInfo.vmSnapshotData;
                String str5 = str3 + str2 + this.flutterApplicationInfo.isolateSnapshotData;
                File file = new File(str4);
                File file2 = new File(str5);
                if (file.exists() && file2.exists()) {
                    arrayList.add("--snapshot-asset-path=" + str3);
                    arrayList.add("--vm-snapshot-data=" + this.flutterApplicationInfo.vmSnapshotData);
                    arrayList.add("--isolate-snapshot-data=" + this.flutterApplicationInfo.isolateSnapshotData);
                } else if ((!file.exists() && file2.exists()) || (file.exists() && !file2.exists())) {
                    Log.i(TAG, "vm_snapshot_data and isolate_snapshot_data. This two files only exist one of them.");
                }
                arrayList.add("--aot-shared-library-name=" + this.flutterApplicationInfo.aotSharedLibraryName);
                arrayList.add("--aot-shared-library-name=" + this.flutterApplicationInfo.nativeLibraryDir + str2 + this.flutterApplicationInfo.aotSharedLibraryName);
                StringBuilder sb7 = new StringBuilder("--cache-dir-path=");
                sb7.append(initResult.engineCachesPath);
                arrayList.add(sb7.toString());
                if (this.flutterApplicationInfo.domainNetworkPolicy != null) {
                    arrayList.add("--domain-network-policy=" + this.flutterApplicationInfo.domainNetworkPolicy);
                }
                if (this.settings.getLogTag() != null) {
                    arrayList.add("--log-tag=" + this.settings.getLogTag());
                }
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                int i16 = bundle != null ? bundle.getInt(OLD_GEN_HEAP_SIZE_META_DATA_KEY) : 0;
                if (i16 == 0) {
                    ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(new ActivityManager.MemoryInfo());
                    i16 = (int) ((r6.totalMem / 1000000.0d) / 2.0d);
                }
                arrayList.add("--old-gen-heap-size=" + i16);
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 12 * 4));
                arrayList.add("--prefetched-default-font-manager");
                if (bundle != null) {
                    if (bundle.getBoolean(ENABLE_IMPELLER_META_DATA_KEY, false)) {
                        arrayList.add(FlutterShellArgs.ARG_ENABLE_IMPELLER);
                    }
                    if (bundle.getBoolean(ENABLE_VULKAN_VALIDATION_META_DATA_KEY, false)) {
                        arrayList.add(FlutterShellArgs.ARG_ENABLE_VULKAN_VALIDATION);
                    }
                    if (bundle.getBoolean(IMPELLER_OPENGL_GPU_TRACING_DATA_KEY, false)) {
                        arrayList.add("--enable-opengl-gpu-tracing");
                    }
                    if (bundle.getBoolean(IMPELLER_VULKAN_GPU_TRACING_DATA_KEY, false)) {
                        arrayList.add("--enable-vulkan-gpu-tracing");
                    }
                    String string = bundle.getString(IMPELLER_BACKEND_META_DATA_KEY);
                    if (string != null) {
                        arrayList.add("--impeller-backend=".concat(string));
                    }
                }
                arrayList.add(str.concat(isLeakVM(bundle) ? "true" : "false"));
                long jUptimeMillis = SystemClock.uptimeMillis() - this.initStartTimestampMillis;
                if (z16) {
                    this.flutterJNI.init(context, (String[]) arrayList.toArray(new String[0]), null, initResult.appStoragePath, initResult.engineCachesPath, jUptimeMillis);
                } else {
                    this.flutterJNI.initNotInMainThread(context, (String[]) arrayList.toArray(new String[0]), null, initResult.appStoragePath, initResult.engineCachesPath, jUptimeMillis);
                }
                this.initialized = true;
                if (traceSection != null) {
                    traceSection.close();
                }
            } catch (Throwable th7) {
                th = th7;
                Throwable th8 = th;
                if (traceSection == null) {
                    throw th8;
                }
                try {
                    traceSection.close();
                    throw th8;
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                    throw th8;
                }
            }
        } catch (Exception e16) {
            Log.e(TAG, "Flutter initialization failed.", e16);
            throw new RuntimeException(e16);
        }
    }

    public String getLookupKeyForAsset(String str, String str2) {
        StringBuilder sb6 = new StringBuilder("packages");
        String str3 = File.separator;
        sb6.append(str3);
        sb6.append(str2);
        sb6.append(str3);
        sb6.append(str);
        return getLookupKeyForAsset(sb6.toString());
    }

    public void startInitialization(Context context, Settings settings) {
        startInitialization(context, settings, true);
    }

    public void startInitializationAsync(Context context, Settings settings) {
        startInitialization(context, settings, false);
    }

    public FlutterLoader(FlutterJNI flutterJNI, ExecutorService executorService) {
        this.initialized = false;
        this.flutterJNI = flutterJNI;
        this.executorService = executorService;
    }

    public void startInitialization(Context context, Settings settings, boolean z16) {
        if (this.settings != null) {
            return;
        }
        if (z16 && Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        TraceSection traceSectionScoped = TraceSection.scoped("FlutterLoader#startInitialization");
        try {
            final Context applicationContext = context.getApplicationContext();
            this.settings = settings;
            this.initStartTimestampMillis = SystemClock.uptimeMillis();
            this.flutterApplicationInfo = ApplicationInfoLoader.load(applicationContext);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.flutter.embedding.engine.loader.FlutterLoader$$c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f271293d.lambda$startInitialization$0(applicationContext);
                }
            });
            this.initResultFuture = this.executorService.submit(new AnonymousClass1(applicationContext));
            if (traceSectionScoped != null) {
                traceSectionScoped.close();
            }
        } catch (Throwable th6) {
            if (traceSectionScoped != null) {
                try {
                    traceSectionScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }
}
