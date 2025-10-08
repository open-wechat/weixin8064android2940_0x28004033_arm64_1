package org.chromium.net.impl;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.tencent.cso.CsoLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.base.ContextUtils;
import org.chromium.base.Log;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.net.NetworkChangeNotifier;
import org.chromium.net.httpflags.BaseFeature;
import org.chromium.net.httpflags.Flags;
import org.chromium.net.httpflags.HttpFlagsLoader;
import org.chromium.net.httpflags.ResolvedFlags;

@JNINamespace("cronet")
/* loaded from: classes11.dex */
public class CronetLibraryLoader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String LOG_FLAG_NAME = "Cronet_log_me";
    private static ResolvedFlags sHttpFlags;
    private static volatile boolean sInitThreadInitDone;
    private static volatile boolean sLibraryLoaded;
    private byte _hellAccFlag_;
    private static final Object sLoadLock = new Object();
    private static final String LIBRARY_NAME = "cronet." + ImplVersion.getCronetVersion();
    public static final String TAG = "CronetLibraryLoader";
    private static final HandlerThread sInitThread = new HandlerThread("CronetInit");
    private static final ConditionVariable sWaitForLibLoad = new ConditionVariable();
    private static final ConditionVariable sHttpFlagsLoaded = new ConditionVariable();

    public interface Natives {
        void cronetInitOnInitThread();

        String getCronetVersion();

        void setMinLogLevel(int i16);
    }

    public static void ensureInitialized(Context context, CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        synchronized (sLoadLock) {
            if (!sInitThreadInitDone) {
                ContextUtils.initApplicationContext(context);
                HandlerThread handlerThread = sInitThread;
                if (!handlerThread.isAlive()) {
                    handlerThread.start();
                }
                postToInitThread(new Runnable() { // from class: org.chromium.net.impl.CronetLibraryLoader.2
                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        CronetLibraryLoader.ensureInitializedOnInitThread();
                    }
                });
            }
            if (!sLibraryLoaded) {
                if (cronetEngineBuilderImpl.libraryLoader() != null) {
                    cronetEngineBuilderImpl.libraryLoader().loadLibrary(LIBRARY_NAME);
                } else {
                    String str = LIBRARY_NAME;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "org/chromium/net/impl/CronetLibraryLoader", "ensureInitialized", "(Landroid/content/Context;Lorg/chromium/net/impl/CronetEngineBuilderImpl;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    ie0.a.f(obj, "org/chromium/net/impl/CronetLibraryLoader", "ensureInitialized", "(Landroid/content/Context;Lorg/chromium/net/impl/CronetEngineBuilderImpl;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                }
                String cronetVersion = ImplVersion.getCronetVersion();
                if (!cronetVersion.equals(CronetLibraryLoaderJni.get().getCronetVersion())) {
                    throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, CronetLibraryLoaderJni.get().getCronetVersion()));
                }
                Log.i(TAG, "Cronet version: %s, arch: %s", cronetVersion, System.getProperty("os.arch"));
                setNativeLoggingLevel();
                sLibraryLoaded = true;
                sWaitForLibLoad.open();
            }
        }
    }

    private static void ensureInitializedFromNative() {
        synchronized (sLoadLock) {
            sLibraryLoaded = true;
            sWaitForLibLoad.open();
        }
    }

    public static void ensureInitializedOnInitThread() throws IOException {
        if (sInitThreadInitDone) {
            return;
        }
        Context applicationContext = ContextUtils.getApplicationContext();
        Flags flagsLoad = HttpFlagsLoader.load(applicationContext);
        if (flagsLoad == null) {
            flagsLoad = (Flags) Flags.newBuilder().build();
        }
        sHttpFlags = ResolvedFlags.resolve(flagsLoad, applicationContext.getPackageName(), ImplVersion.getCronetVersion());
        sHttpFlagsLoaded.open();
        ResolvedFlags.Value value = sHttpFlags.flags().get(LOG_FLAG_NAME);
        if (value != null) {
            Log.i(TAG, "HTTP flags log line: %s", value.getStringValue());
        }
        NetworkChangeNotifier.init();
        NetworkChangeNotifier.registerToReceiveNotificationsAlways();
        sWaitForLibLoad.block();
        CronetLibraryLoaderJni.get().cronetInitOnInitThread();
        sInitThreadInitDone = true;
    }

    private static byte[] getBaseFeatureOverrides() {
        sHttpFlagsLoaded.block();
        return BaseFeature.getOverrides(sHttpFlags).toByteArray();
    }

    private static String getDefaultUserAgent() {
        return UserAgent.from(ContextUtils.getApplicationContext());
    }

    public static void initCronetInJavaWithoutLoadSo(Context context) {
        synchronized (sLoadLock) {
            if (!sInitThreadInitDone) {
                ContextUtils.initApplicationContext(context);
                HandlerThread handlerThread = sInitThread;
                if (!handlerThread.isAlive()) {
                    handlerThread.start();
                }
                postToInitThread(new Runnable() { // from class: org.chromium.net.impl.CronetLibraryLoader.1
                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        CronetLibraryLoader.ensureInitializedOnInitThread();
                    }
                });
            }
        }
    }

    public static String libraryName() {
        return LIBRARY_NAME;
    }

    private static boolean onInitThread() {
        return sInitThread.getLooper() == Looper.myLooper();
    }

    public static void postToInitThread(Runnable runnable) {
        if (onInitThread()) {
            runnable.run();
        } else {
            new Handler(sInitThread.getLooper()).post(runnable);
        }
    }

    private static void setNativeLoggingLevel() {
        int i16;
        if (Log.isLoggable("chromium", 2)) {
            i16 = -2;
        } else if (!Log.isLoggable("chromium", 3)) {
            return;
        } else {
            i16 = -1;
        }
        CronetLibraryLoaderJni.get().setMinLogLevel(i16);
    }

    private static void setNetworkThreadPriorityOnNetworkThread(int i16) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(i16);
    }
}
