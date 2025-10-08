package com.tencent.tinker.loader;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.tencent.tinker.loader.app.TinkerApplication;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareFileLockHelper;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class TinkerDexOptimizer {
    private static final String INTERPRET_LOCK_FILE_NAME = "interpret.lock";
    private static final int SHELL_COMMAND_TRANSACTION = 1598246212;
    private static final String TAG = "Tinker.ParallelDex";
    private static final ResultReceiver sEmptyResultReceiver;
    private static final Handler sHandler;
    private static final PackageManager[] sSynchronizedPMCache;
    private static final int[] sPerformDexOptSecondaryTransactionCode = {-1};
    private static final IBinder[] sPMSBinderProxy = {null};

    public static class OptimizeWorker {
        private static ClassLoader patchClassLoaderStrongRef;
        private final ResultCallback callback;
        private final Context context;
        private final File dexFile;
        private final File optimizedDir;
        private final String targetISA;
        private final boolean useDLC;
        private final boolean useEmergencyMode;
        private final boolean useInterpretMode;

        public OptimizeWorker(Context context, File file, File file2, boolean z16, boolean z17, String str, boolean z18, ResultCallback resultCallback) {
            this.context = context;
            this.dexFile = file;
            this.optimizedDir = file2;
            this.useInterpretMode = z16;
            this.useDLC = z17;
            this.callback = resultCallback;
            this.targetISA = str;
            this.useEmergencyMode = z18;
        }

        public boolean run() {
            ResultCallback resultCallback;
            try {
                if (!SharePatchFileUtil.isLegalFile(this.dexFile) && (resultCallback = this.callback) != null) {
                    resultCallback.onFailed(this.dexFile, this.optimizedDir, new IOException("dex file " + this.dexFile.getAbsolutePath() + " is not exist!"));
                    return false;
                }
                ResultCallback resultCallback2 = this.callback;
                if (resultCallback2 != null) {
                    resultCallback2.onStart(this.dexFile, this.optimizedDir);
                }
                final String strOptimizedPathFor = SharePatchFileUtil.optimizedPathFor(this.dexFile, this.optimizedDir);
                if (!ShareTinkerInternals.isArkHotRuning()) {
                    if (this.useInterpretMode) {
                        TinkerDexOptimizer.interpretDex2Oat(this.dexFile.getAbsolutePath(), strOptimizedPathFor, this.targetISA);
                    } else if (TinkerApplication.getInstance().isUseInterpretModeOnSupported32BitSystem() && ShareTinkerInternals.isVersionInRange(21, 25, true) && ShareTinkerInternals.is32BitEnv()) {
                        try {
                            ShareTinkerLog.i(TinkerDexOptimizer.TAG, "dexopt with interpret mode on 32bit supported system was enabled.", new Object[0]);
                            TinkerDexOptimizer.interpretDex2Oat(this.dexFile.getAbsolutePath(), strOptimizedPathFor, this.targetISA);
                        } catch (Throwable th6) {
                            ShareTinkerLog.printErrStackTrace(TinkerDexOptimizer.TAG, th6, "exception occurred on dexopt triggering.", new Object[0]);
                        }
                        if (!SharePatchFileUtil.isLegalFile(new File(strOptimizedPathFor))) {
                            ShareTinkerLog.w(TinkerDexOptimizer.TAG, "interpret dexopt failure, compensate with system method.", new Object[0]);
                            DexFile.loadDex(this.dexFile.getAbsolutePath(), strOptimizedPathFor, 0);
                        }
                    } else if (!ShareTinkerInternals.isNewerOrEqualThanVersion(26, true)) {
                        DexFile.loadDex(this.dexFile.getAbsolutePath(), strOptimizedPathFor, 0);
                    } else if (ShareTinkerInternals.isNewerOrEqualThanVersion(29, true)) {
                        TinkerDexOptimizer.createFakeODexPathStructureOnDemand(strOptimizedPathFor);
                        patchClassLoaderStrongRef = NewClassLoaderInjector.triggerDex2Oat(this.context, this.optimizedDir, this.useDLC, this.dexFile.getAbsolutePath());
                        Runnable runnable = new Runnable() { // from class: com.tencent.tinker.loader.TinkerDexOptimizer.OptimizeWorker.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    TinkerDexOptimizer.triggerPMDexOptOnDemand(OptimizeWorker.this.context, OptimizeWorker.this.dexFile.getAbsolutePath(), strOptimizedPathFor);
                                    if (OptimizeWorker.this.useEmergencyMode) {
                                        return;
                                    }
                                    StringBuilder sb6 = new StringBuilder();
                                    String str = strOptimizedPathFor;
                                    sb6.append(str.substring(0, str.lastIndexOf(ShareConstants.ODEX_SUFFIX)));
                                    sb6.append(ShareConstants.VDEX_SUFFIX);
                                    TinkerDexOptimizer.waitUntilFileGeneratedOrTimeout(OptimizeWorker.this.context, sb6.toString(), new Long[0]);
                                } catch (Throwable th7) {
                                    try {
                                        ShareTinkerLog.printErrStackTrace(TinkerDexOptimizer.TAG, th7, "Fail to call triggerPMDexOptAsyncOnDemand.", new Object[0]);
                                        if (OptimizeWorker.this.useEmergencyMode) {
                                            return;
                                        }
                                        StringBuilder sb7 = new StringBuilder();
                                        String str2 = strOptimizedPathFor;
                                        sb7.append(str2.substring(0, str2.lastIndexOf(ShareConstants.ODEX_SUFFIX)));
                                        sb7.append(ShareConstants.VDEX_SUFFIX);
                                        TinkerDexOptimizer.waitUntilFileGeneratedOrTimeout(OptimizeWorker.this.context, sb7.toString(), new Long[0]);
                                    } catch (Throwable th8) {
                                        if (!OptimizeWorker.this.useEmergencyMode) {
                                            StringBuilder sb8 = new StringBuilder();
                                            String str3 = strOptimizedPathFor;
                                            sb8.append(str3.substring(0, str3.lastIndexOf(ShareConstants.ODEX_SUFFIX)));
                                            sb8.append(ShareConstants.VDEX_SUFFIX);
                                            TinkerDexOptimizer.waitUntilFileGeneratedOrTimeout(OptimizeWorker.this.context, sb8.toString(), new Long[0]);
                                        }
                                        throw th8;
                                    }
                                }
                            }
                        };
                        if (this.useEmergencyMode) {
                            new Thread(runnable, "TinkerDex2oatTrigger").start();
                        } else {
                            runnable.run();
                        }
                    } else {
                        patchClassLoaderStrongRef = NewClassLoaderInjector.triggerDex2Oat(this.context, this.optimizedDir, this.useDLC, this.dexFile.getAbsolutePath());
                    }
                }
                File file = new File(strOptimizedPathFor);
                if (!SharePatchFileUtil.isLegalFile(file) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(file)) {
                    FileNotFoundException fileNotFoundException = new FileNotFoundException("Odex file: " + file.getAbsolutePath() + " does not exist.");
                    ResultCallback resultCallback3 = this.callback;
                    if (resultCallback3 != null) {
                        resultCallback3.onFailed(this.dexFile, this.optimizedDir, fileNotFoundException);
                    }
                    return false;
                }
                ResultCallback resultCallback4 = this.callback;
                if (resultCallback4 != null) {
                    resultCallback4.onSuccess(this.dexFile, this.optimizedDir, file);
                }
                return true;
            } catch (Throwable th7) {
                ShareTinkerLog.e(TinkerDexOptimizer.TAG, "Failed to optimize dex: " + this.dexFile.getAbsolutePath(), th7);
                ResultCallback resultCallback5 = this.callback;
                if (resultCallback5 != null) {
                    resultCallback5.onFailed(this.dexFile, this.optimizedDir, th7);
                }
                return false;
            }
        }
    }

    public interface ResultCallback {
        void onFailed(File file, File file2, Throwable th6);

        void onStart(File file, File file2);

        void onSuccess(File file, File file2, File file3);
    }

    public static class StreamConsumer {
        static final Executor STREAM_CONSUMER = Executors.newSingleThreadExecutor();

        private StreamConsumer() {
        }

        public static void consumeInputStream(final InputStream inputStream) {
            STREAM_CONSUMER.execute(new Runnable() { // from class: com.tencent.tinker.loader.TinkerDexOptimizer.StreamConsumer.1
                @Override // java.lang.Runnable
                public void run() throws IOException {
                    if (inputStream == null) {
                        return;
                    }
                    do {
                        try {
                        } catch (IOException unused) {
                        } catch (Throwable th6) {
                            try {
                                inputStream.close();
                            } catch (Exception unused2) {
                            }
                            throw th6;
                        }
                    } while (inputStream.read(new byte[256]) > 0);
                    try {
                        inputStream.close();
                    } catch (Exception unused3) {
                    }
                }
            });
        }
    }

    static {
        Handler handler = new Handler(Looper.getMainLooper());
        sHandler = handler;
        sEmptyResultReceiver = new ResultReceiver(handler);
        sSynchronizedPMCache = new PackageManager[]{null};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createFakeODexPathStructureOnDemand(String str) {
        if (ShareTinkerInternals.isNewerOrEqualThanVersion(29, true)) {
            ShareTinkerLog.i(TAG, "Creating fake odex path structure.", new Object[0]);
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            try {
                file.createNewFile();
            } catch (Throwable unused) {
            }
        }
    }

    private static void executePMSShellCommand(Context context, String[] strArr) {
        Parcel parcelObtain;
        Parcel parcelObtain2;
        IBinder pMSBinderProxy = getPMSBinderProxy(context);
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        Parcel parcel = null;
        try {
            ShareTinkerLog.i(TAG, "[+] Execute shell cmd, args: %s", Arrays.toString(strArr));
            parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain = Parcel.obtain();
            } catch (Throwable th6) {
                th = th6;
                parcelObtain = null;
            }
        } catch (Throwable th7) {
            th = th7;
            parcelObtain = null;
        }
        try {
            parcelObtain2.writeFileDescriptor(FileDescriptor.in);
            parcelObtain2.writeFileDescriptor(FileDescriptor.out);
            parcelObtain2.writeFileDescriptor(FileDescriptor.err);
            parcelObtain2.writeStringArray(strArr);
            parcelObtain2.writeStrongBinder(null);
            sEmptyResultReceiver.writeToParcel(parcelObtain2, 0);
            pMSBinderProxy.transact(SHELL_COMMAND_TRANSACTION, parcelObtain2, parcelObtain, 0);
            parcelObtain.readException();
            ShareTinkerLog.i(TAG, "[+] Execute shell cmd done.", new Object[0]);
            parcelObtain.recycle();
            parcelObtain2.recycle();
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        } catch (Throwable th8) {
            th = th8;
            parcel = parcelObtain2;
            try {
                throw new IllegalStateException("Failure on executing shell cmd.", th);
            } catch (Throwable th9) {
                if (parcelObtain != null) {
                    parcelObtain.recycle();
                }
                if (parcel != null) {
                    parcel.recycle();
                }
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th9;
            }
        }
    }

    private static IBinder getPMSBinderProxy(Context context) {
        IBinder[] iBinderArr = sPMSBinderProxy;
        synchronized (iBinderArr) {
            IBinder iBinder = iBinderArr[0];
            if (iBinder != null && iBinder.isBinderAlive()) {
                return iBinder;
            }
            try {
                IBinder iBinder2 = (IBinder) ShareReflectUtil.findMethod(Class.forName("android.os.ServiceManager"), "getService", (Class<?>[]) new Class[]{String.class}).invoke(null, "package");
                iBinderArr[0] = iBinder2;
                return iBinder2;
            } catch (Throwable th6) {
                if (th6 instanceof InvocationTargetException) {
                    throw new IllegalStateException(th6.getTargetException());
                }
                throw new IllegalStateException(th6);
            }
        }
    }

    private static final PackageManager getSynchronizedPackageManager(Context context) {
        PackageManager[] packageManagerArr = sSynchronizedPMCache;
        synchronized (packageManagerArr) {
            try {
                try {
                    if (packageManagerArr[0] != null) {
                        IBinder[] iBinderArr = sPMSBinderProxy;
                        synchronized (iBinderArr) {
                            IBinder iBinder = iBinderArr[0];
                            if (iBinder != null && iBinder.isBinderAlive()) {
                                return packageManagerArr[0];
                            }
                        }
                    }
                    final IBinder pMSBinderProxy = getPMSBinderProxy(context);
                    Object objInvoke = ShareReflectUtil.findMethod(Class.forName("android.content.pm.IPackageManager$Stub"), "asInterface", (Class<?>[]) new Class[]{IBinder.class}).invoke(null, (IBinder) Proxy.newProxyInstance(context.getClassLoader(), pMSBinderProxy.getClass().getInterfaces(), new InvocationHandler() { // from class: com.tencent.tinker.loader.TinkerDexOptimizer.2
                        @Override // java.lang.reflect.InvocationHandler
                        public Object invoke(Object obj, Method method, Object[] objArr) {
                            if ("transact".equals(method.getName())) {
                                objArr[3] = 0;
                            }
                            return method.invoke(pMSBinderProxy, objArr);
                        }
                    }));
                    Class<?> cls = Class.forName("android.app.ApplicationPackageManager");
                    if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                    PackageManager packageManager = (PackageManager) ShareReflectUtil.findConstructor(cls, (Class<?>[]) new Class[]{context.getClass(), Class.forName("android.content.pm.IPackageManager")}).newInstance(context, objInvoke);
                    packageManagerArr[0] = packageManager;
                    return packageManager;
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(e16.getTargetException());
                }
            } catch (Throwable th6) {
                if (th6 instanceof IllegalStateException) {
                    throw th6;
                }
                throw new IllegalStateException(th6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void interpretDex2Oat(String str, String str2, String str3) throws Throwable {
        ShareFileLockHelper fileLock;
        File file = new File(str2);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            fileLock = ShareFileLockHelper.getFileLock(new File(file.getParentFile(), INTERPRET_LOCK_FILE_NAME));
        } catch (Throwable th6) {
            th = th6;
            fileLock = null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("dex2oat");
            int i16 = Build.VERSION.SDK_INT;
            arrayList.add("--runtime-arg");
            arrayList.add("-classpath");
            arrayList.add("--runtime-arg");
            arrayList.add("&");
            arrayList.add("--dex-file=" + str);
            arrayList.add("--oat-file=" + str2);
            arrayList.add("--instruction-set=" + str3);
            if (i16 > 25) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=interpret-only");
            }
            ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
            processBuilder.redirectErrorStream(true);
            Process processStart = processBuilder.start();
            StreamConsumer.consumeInputStream(processStart.getInputStream());
            StreamConsumer.consumeInputStream(processStart.getErrorStream());
            try {
                int iWaitFor = processStart.waitFor();
                if (iWaitFor != 0) {
                    throw new IOException("dex2oat works unsuccessfully, exit code: " + iWaitFor);
                }
                if (fileLock != null) {
                    try {
                        fileLock.close();
                    } catch (IOException e16) {
                        ShareTinkerLog.w(TAG, "release interpret Lock error", e16);
                    }
                }
            } catch (InterruptedException e17) {
                throw new IOException("dex2oat is interrupted, msg: " + e17.getMessage(), e17);
            }
        } catch (Throwable th7) {
            th = th7;
            if (fileLock != null) {
                try {
                    fileLock.close();
                } catch (IOException e18) {
                    ShareTinkerLog.w(TAG, "release interpret Lock error", e18);
                }
            }
            throw th;
        }
    }

    public static boolean optimizeAll(Context context, Collection<File> collection, File file, boolean z16, boolean z17, ResultCallback resultCallback) {
        return optimizeAll(context, collection, file, false, z16, ShareTinkerInternals.getCurrentInstructionSet(), z17, resultCallback);
    }

    private static void performBgDexOptJob(Context context) {
        executePMSShellCommand(context, new String[]{"bg-dexopt-job", context.getPackageName()});
    }

    private static void performDexOptSecondary(Context context) {
        String[] strArr = new String[6];
        strArr[0] = "compile";
        strArr[1] = "-f";
        strArr[2] = "--secondary-dex";
        strArr[3] = "-m";
        strArr[4] = ShareTinkerInternals.isNewerOrEqualThanVersion(31, true) ? "verify" : "speed-profile";
        strArr[5] = context.getPackageName();
        executePMSShellCommand(context, strArr);
    }

    private static void performDexOptSecondaryByTransactionCode(Context context) throws Throwable {
        Parcel parcel;
        boolean z16;
        Parcel parcelObtain;
        int[] iArr = sPerformDexOptSecondaryTransactionCode;
        synchronized (iArr) {
            parcel = null;
            z16 = true;
            if (iArr[0] == -1) {
                try {
                    Method methodFindMethod = ShareReflectUtil.findMethod((Class<?>) Class.class, "getDeclaredField", (Class<?>[]) new Class[]{String.class});
                    methodFindMethod.setAccessible(true);
                    Field field = (Field) methodFindMethod.invoke(Class.forName("android.content.pm.IPackageManager$Stub"), "TRANSACTION_performDexOptSecondary");
                    field.setAccessible(true);
                    iArr[0] = ((Integer) field.get(null)).intValue();
                } catch (Throwable th6) {
                    throw new IllegalStateException("Cannot query transaction code of performDexOptSecondary.", th6);
                }
            }
        }
        ShareTinkerLog.i(TAG, "[+] performDexOptSecondaryByTransactionCode, code: %s", Integer.valueOf(iArr[0]));
        IBinder pMSBinderProxy = getPMSBinderProxy(context);
        try {
            parcelObtain = Parcel.obtain();
            try {
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(pMSBinderProxy.getInterfaceDescriptor());
                    parcelObtain.writeString(context.getPackageName());
                    parcelObtain.writeString(ShareTinkerInternals.isNewerOrEqualThanVersion(31, true) ? "verify" : "speed-profile");
                    parcelObtain.writeInt(1);
                    if (!pMSBinderProxy.transact(iArr[0], parcelObtain, parcelObtain2, 0)) {
                        throw new IllegalStateException("Binder transaction failure.");
                    }
                    try {
                        parcelObtain2.readException();
                        if (parcelObtain2.readInt() == 0) {
                            z16 = false;
                        }
                        if (!z16) {
                            ShareTinkerLog.w(TAG, "[!] System API return false.", new Object[0]);
                        }
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return;
                    } finally {
                        IllegalStateException illegalStateException = new IllegalStateException(th);
                    }
                } catch (RemoteException th7) {
                    throw new IllegalStateException(th7);
                }
            } catch (Throwable th8) {
                th = th8;
            }
            th = th8;
        } catch (Throwable th9) {
            th = th9;
            parcelObtain = null;
        }
        if (0 != 0) {
            parcel.recycle();
        }
        if (parcelObtain != null) {
            parcelObtain.recycle();
        }
        throw th;
    }

    private static void registerDexModule(Context context, String str) {
        PackageManager synchronizedPackageManager = getSynchronizedPackageManager(context);
        try {
            ShareReflectUtil.findMethod(synchronizedPackageManager, "registerDexModule", (Class<?>[]) new Class[]{String.class, Class.forName("android.content.pm.PackageManager$DexModuleRegisterCallback")}).invoke(synchronizedPackageManager, str, null);
        } catch (InvocationTargetException e16) {
            throw new IllegalStateException(e16.getTargetException());
        } catch (Throwable th6) {
            if (!(th6 instanceof IllegalStateException)) {
                throw new IllegalStateException(th6);
            }
            throw th6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void triggerPMDexOptOnDemand(Context context, String str, String str2) {
        if (!ShareTinkerInternals.isNewerOrEqualThanVersion(29, true)) {
            ShareTinkerLog.w(TAG, "[+] Not API 29, 30 and newer device, skip triggering dexopt.", new Object[0]);
            return;
        }
        ShareTinkerLog.i(TAG, "[+] Hit target device, do dexopt logic now.", new Object[0]);
        File file = new File(str2);
        if (SharePatchFileUtil.isLegalFile(file)) {
            ShareTinkerLog.i(TAG, "[+] Oat file %s should be valid, skip triggering dexopt.", str2);
            return;
        }
        File file2 = new File(str);
        for (int i16 = 0; i16 < 10; i16++) {
            if (triggerSecondaryDexOpt(context, file2, file, true)) {
                return;
            }
        }
        if (SharePatchFileUtil.isLegalFile(file)) {
            return;
        }
        String str3 = Build.MANUFACTURER;
        if (!"huawei".equalsIgnoreCase(str3) && !"honor".equalsIgnoreCase(str3)) {
            throw new IllegalStateException("No odex file was generated after calling performDexOptSecondary");
        }
        for (int i17 = 0; i17 < 5; i17++) {
            try {
                registerDexModule(context, str);
            } catch (Throwable th6) {
                ShareTinkerLog.printErrStackTrace(TAG, th6, "[-] Error.", new Object[0]);
            }
            if (SharePatchFileUtil.isLegalFile(file)) {
                break;
            }
            SystemClock.sleep(3000L);
        }
        if (!SharePatchFileUtil.isLegalFile(file)) {
            throw new IllegalStateException("No odex file was generated after calling registerDexModule");
        }
    }

    private static boolean triggerSecondaryDexOpt(Context context, File file, File file2, boolean z16) {
        try {
            performDexOptSecondary(context);
            if (SharePatchFileUtil.isLegalFile(file2)) {
                return true;
            }
        } catch (Throwable th6) {
            ShareTinkerLog.printErrStackTrace(TAG, th6, "[-] Error.", new Object[0]);
        }
        try {
            performBgDexOptJob(context);
            if (SharePatchFileUtil.isLegalFile(file2)) {
                return true;
            }
        } catch (Throwable th7) {
            ShareTinkerLog.printErrStackTrace(TAG, th7, "[-] Error.", new Object[0]);
        }
        try {
            performDexOptSecondaryByTransactionCode(context);
            if (SharePatchFileUtil.isLegalFile(file2)) {
                return true;
            }
        } catch (Throwable th8) {
            ShareTinkerLog.printErrStackTrace(TAG, th8, "[-] Error.", new Object[0]);
        }
        return z16 ? waitUntilFileGeneratedOrTimeout(context, file2.getAbsolutePath(), 3000L) : SharePatchFileUtil.isLegalFile(file2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean waitUntilFileGeneratedOrTimeout(Context context, String str, Long... lArr) {
        File file = new File(str);
        if (lArr == null || lArr.length <= 0) {
            lArr = new Long[]{1000L, 2000L, 4000L, 8000L, 16000L, 32000L};
        }
        int i16 = 0;
        while (!SharePatchFileUtil.isLegalFile(file) && i16 < lArr.length) {
            int i17 = i16 + 1;
            SystemClock.sleep(lArr[i16].longValue());
            ShareTinkerLog.w(TAG, "[!] File %s does not exist after waiting %s time(s), wait again.", str, Integer.valueOf(i17));
            i16 = i17;
        }
        if (SharePatchFileUtil.isLegalFile(file)) {
            ShareTinkerLog.i(TAG, "[+] File %s was found.", str);
            return true;
        }
        ShareTinkerLog.e(TAG, "[-] File %s does not exist after waiting for %s times.", str, Integer.valueOf(lArr.length));
        return false;
    }

    public static boolean optimizeAll(Context context, Collection<File> collection, File file, boolean z16, boolean z17, String str, boolean z18, ResultCallback resultCallback) {
        ArrayList arrayList = new ArrayList(collection);
        Collections.sort(arrayList, new Comparator<File>() { // from class: com.tencent.tinker.loader.TinkerDexOptimizer.1
            @Override // java.util.Comparator
            public int compare(File file2, File file3) {
                long length = file2.length();
                long length2 = file3.length();
                if (length < length2) {
                    return 1;
                }
                return length == length2 ? 0 : -1;
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!new OptimizeWorker(context, (File) it.next(), file, z16, z17, str, z18, resultCallback).run()) {
                return false;
            }
        }
        return true;
    }
}
