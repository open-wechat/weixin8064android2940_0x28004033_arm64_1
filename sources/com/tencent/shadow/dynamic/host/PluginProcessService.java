package com.tencent.shadow.dynamic.host;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.dynamic.host.BasePluginProcessService;
import ie0.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import je0.c;

/* loaded from: classes11.dex */
public class PluginProcessService extends BasePluginProcessService implements IBinder.DeathRecipient {
    private static PluginProcessService sSelf;
    private static ISystemServiceManager sSystemServiceManager;
    private byte _hellAccFlag_;
    private PluginLoaderImpl mPluginLoader;
    private UuidManager mUuidManager;
    private static final Logger logger = LoggerFactory.getLogger("Shadow.PluginProcessService");
    private static final Object ppsIdLock = new Object();
    private static String sPpsId = "";
    static final BasePluginProcessService.ActivityHolder sActivityHolder = new BasePluginProcessService.ActivityHolder();
    private final PpsBinder mPpsControllerBinder = new PpsBinder(this);
    private Handler mMainHandler = new Handler(Looper.getMainLooper());
    private Runnable mKillSelfTask = new Runnable() { // from class: com.tencent.shadow.dynamic.host.PluginProcessService.1
        private byte _hellAccFlag_;

        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PluginProcessService.logger.error("kill-self task will run.");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/shadow/dynamic/host/PluginProcessService$1", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
            System.exit(((Integer) arrayList.get(0)).intValue());
            a.f(obj, "com/tencent/shadow/dynamic/host/PluginProcessService$1", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        }
    };
    private boolean mRuntimeLoaded = false;
    private String mLoaderUuid = "";

    /* renamed from: com.tencent.shadow.dynamic.host.PluginProcessService$1 */
    public class AnonymousClass1 implements Runnable {
        private byte _hellAccFlag_;

        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PluginProcessService.logger.error("kill-self task will run.");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/shadow/dynamic/host/PluginProcessService$1", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
            System.exit(((Integer) arrayList.get(0)).intValue());
            a.f(obj, "com/tencent/shadow/dynamic/host/PluginProcessService$1", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        }
    }

    private static void checkApkFileExists(String str, InstalledApk installedApk) throws FailedException {
        String str2;
        if (installedApk == null || ((str2 = installedApk.apkFilePath) == null && installedApk.apkFd == null)) {
            throw new FailedException(3003, "uuid==" + str + "\u7684 apkFile \u6ca1\u6709\u627e\u5230\u3002");
        }
        if (str2 != null) {
            File file = new File(installedApk.apkFilePath);
            if (file.exists()) {
                return;
            }
            throw new FailedException(3003, file.getAbsolutePath() + "\u6587\u4ef6\u4e0d\u5b58\u5728");
        }
    }

    private void checkUuidManagerNotNull() throws FailedException {
        if (this.mUuidManager == null) {
            throw new FailedException(3004, "mUuidManager == null");
        }
    }

    public static Application.ActivityLifecycleCallbacks getActivityHolder() {
        return sActivityHolder;
    }

    public static PluginProcessService getInstance() {
        return sSelf;
    }

    public static String getPpsId() {
        String str;
        synchronized (ppsIdLock) {
            str = sPpsId;
        }
        return str;
    }

    public static ISystemServiceManager getServiceManager() {
        return sSystemServiceManager;
    }

    private void killSelf() {
        Logger logger2 = logger;
        logger2.info("PluginProcessService found binderDied: killSelf");
        logger2.flush();
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/shadow/dynamic/host/PluginProcessService", "killSelf", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        a.f(obj, "com/tencent/shadow/dynamic/host/PluginProcessService", "killSelf", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    private void setUuid(String str) throws FailedException {
        if (this.mLoaderUuid.isEmpty()) {
            this.mLoaderUuid = str;
        } else {
            if (this.mLoaderUuid.equals(str)) {
                return;
            }
            throw new FailedException(3006, "\u5df2\u8bbe\u7f6e\u8fc7uuid==" + this.mLoaderUuid + "\u8bd5\u56fe\u8bbe\u7f6euuid==" + str);
        }
    }

    public void bindLifecycleListener(IBinder iBinder) throws RemoteException {
        try {
            iBinder.linkToDeath(this, 0);
        } catch (RemoteException e16) {
            logger.error("bindLifecycleListener to binder failed", (Throwable) e16);
            throw new RuntimeException(e16);
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        killSelf();
    }

    public PpsStatus checkPpsId(String str) {
        PpsStatus ppsStatus;
        synchronized (ppsIdLock) {
            logger.info("checkPpsId(" + str + ") -> sPpsId = (" + sPpsId + ")");
            if (sPpsId.isEmpty()) {
                sPpsId = str;
            }
            if (!sPpsId.equals(str)) {
                this.mMainHandler.removeCallbacks(this.mKillSelfTask);
                this.mMainHandler.postDelayed(this.mKillSelfTask, 50L);
            }
            ppsStatus = getPpsStatus();
        }
        return ppsStatus;
    }

    public void exit() throws InterruptedException {
        Logger logger2 = logger;
        if (logger2.isInfoEnabled()) {
            logger2.info("exit");
        }
        sActivityHolder.finishAll();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/shadow/dynamic/host/PluginProcessService", "exit", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        a.f(obj, "com/tencent/shadow/dynamic/host/PluginProcessService", "exit", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        try {
            wait();
        } catch (InterruptedException unused) {
        }
    }

    public IBinder getPluginLoader() {
        return this.mPluginLoader;
    }

    public PpsStatus getPpsStatus() {
        return new PpsStatus(this.mLoaderUuid, this.mRuntimeLoaded, this.mPluginLoader != null, this.mUuidManager != null, getPpsId());
    }

    public void initCrashHandlerByFd(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        logger.info("initCrashHandlerByFd call for " + parcelFileDescriptor.getFd() + ", " + parcelFileDescriptor2.getFd());
        FdCrashHandlerGuest.getCallback().init(parcelFileDescriptor, parcelFileDescriptor2);
    }

    public void loadPluginLoader(String str) throws FailedException, IOException {
        Logger logger2 = logger;
        logger2.info("loadPluginLoader uuid:" + str + " mPluginLoader:" + this.mPluginLoader);
        checkUuidManagerNotNull();
        setUuid(str);
        if (this.mPluginLoader != null) {
            throw new FailedException(FailedException.ERROR_CODE_RELOAD_LOADER_EXCEPTION, "\u91cd\u590d\u8c03\u7528loadPluginLoader");
        }
        try {
            try {
                InstalledApk pluginLoader = this.mUuidManager.getPluginLoader(str);
                ParcelFileDescriptor androidJar = this.mUuidManager.getAndroidJar();
                if (logger2.isInfoEnabled()) {
                    logger2.info("\u53d6\u51fauuid==" + str + "\u7684Loader apk:" + pluginLoader.apkFilePath);
                }
                checkApkFileExists(str, pluginLoader);
                PluginLoaderImpl pluginLoaderImplLoad = new LoaderImplLoader().load(pluginLoader, str, getApplicationContext(), androidJar);
                pluginLoaderImplLoad.setUuidManager(this.mUuidManager);
                if (androidJar != null) {
                    androidJar.close();
                }
                pluginLoader.closeIfNeeded();
                this.mPluginLoader = pluginLoaderImplLoad;
            } catch (FailedException e16) {
                Logger logger3 = logger;
                if (logger3.isErrorEnabled()) {
                    logger3.error("loadPluginLoader\u53d1\u751fFailedException", (Throwable) e16);
                }
                throw e16;
            } catch (RuntimeException e17) {
                Logger logger4 = logger;
                if (logger4.isErrorEnabled()) {
                    logger4.error("loadPluginLoader\u53d1\u751fRuntimeException", (Throwable) e17);
                }
                throw new FailedException(e17);
            } catch (Exception e18) {
                e = e18;
                Logger logger5 = logger;
                if (logger5.isErrorEnabled()) {
                    logger5.error("loadPluginLoader\u53d1\u751fException", e);
                }
                if (e.getCause() != null) {
                    e = e.getCause();
                }
                throw new FailedException(3002, "\u52a0\u8f7d\u52a8\u6001\u5b9e\u73b0\u5931\u8d25 cause\uff1a" + e.getMessage());
            }
        } catch (RemoteException e19) {
            Logger logger6 = logger;
            if (logger6.isErrorEnabled()) {
                logger6.error("\u83b7\u53d6Loader Apk\u5931\u8d25", (Throwable) e19);
            }
            throw new FailedException(3005, e19.getMessage());
        } catch (NotFoundException e26) {
            throw new FailedException(3003, "uuid==" + str + "\u7684PluginLoader\u6ca1\u6709\u627e\u5230\u3002cause:" + e26.getMessage());
        }
    }

    public void loadPluginLoaderByApk(String str, InstalledApk installedApk, ParcelFileDescriptor parcelFileDescriptor) throws FailedException, IOException {
        logger.info("loadPluginLoaderByApk:" + installedApk);
        if (this.mPluginLoader != null) {
            throw new FailedException(FailedException.ERROR_CODE_RELOAD_LOADER_EXCEPTION, "\u91cd\u590d\u8c03\u7528loadPluginLoader");
        }
        try {
            if (parcelFileDescriptor == null || installedApk == null) {
                throw new FailedException(3003, "PluginLoader\u6ca1\u6709\u627e\u5230: androidJar:" + parcelFileDescriptor + "; " + installedApk);
            }
            checkApkFileExists(null, installedApk);
            PluginLoaderImpl pluginLoaderImplLoad = new LoaderImplLoader().load(installedApk, str, getApplicationContext(), parcelFileDescriptor);
            pluginLoaderImplLoad.setUuidManager(this.mUuidManager);
            parcelFileDescriptor.close();
            installedApk.closeIfNeeded();
            this.mPluginLoader = pluginLoaderImplLoad;
        } catch (FailedException e16) {
            logger.error("loadPluginLoader\u53d1\u751fFailedException", (Throwable) e16);
            throw e16;
        } catch (RuntimeException e17) {
            logger.error("loadPluginLoader\u53d1\u751fRuntimeException", (Throwable) e17);
            throw new FailedException(e17);
        } catch (Exception e18) {
            e = e18;
            logger.error("loadPluginLoader\u53d1\u751fException", e);
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new FailedException(3002, "\u52a0\u8f7d\u52a8\u6001\u5b9e\u73b0\u5931\u8d25 cause\uff1a" + e.getMessage());
        }
    }

    public void loadRuntime(String str) throws FailedException {
        checkUuidManagerNotNull();
        setUuid(str);
        if (this.mRuntimeLoaded) {
            throw new FailedException(FailedException.ERROR_CODE_RELOAD_RUNTIME_EXCEPTION, "\u91cd\u590d\u8c03\u7528loadRuntime");
        }
        try {
            Logger logger2 = logger;
            if (logger2.isInfoEnabled()) {
                logger2.info("loadRuntime uuid:" + str);
            }
            try {
                try {
                    InstalledApk runtime = this.mUuidManager.getRuntime(str);
                    InstalledApk installedApk = new InstalledApk(runtime.apkFilePath, runtime.oDexPath, runtime.libraryPath);
                    if (DynamicRuntime.loadRuntime(installedApk)) {
                        DynamicRuntime.saveLastRuntimeInfo(this, installedApk);
                    }
                    this.mRuntimeLoaded = true;
                } catch (RemoteException e16) {
                    throw new FailedException(3005, e16.getMessage());
                }
            } catch (NotFoundException e17) {
                throw new FailedException(3003, "uuid==" + str + "\u7684Runtime\u6ca1\u6709\u627e\u5230\u3002cause:" + e17.getMessage());
            }
        } catch (RuntimeException e18) {
            Logger logger3 = logger;
            if (logger3.isErrorEnabled()) {
                logger3.error("loadRuntime\u53d1\u751fRuntimeException", (Throwable) e18);
            }
            throw new FailedException(e18);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        logger.info("onBind:" + intent);
        return this.mPpsControllerBinder;
    }

    @Override // com.tencent.shadow.dynamic.host.BasePluginProcessService, android.app.Service
    public void onCreate() {
        sSelf = this;
        super.onCreate();
    }

    @Override // com.tencent.shadow.dynamic.host.BasePluginProcessService, android.app.Service
    public boolean onUnbind(Intent intent) {
        logger.info("onUnbind:" + intent);
        return super.onUnbind(intent);
    }

    public void setHostOpenedFds(Map<String, ParcelFileDescriptor> map) {
        HostOpenPathDelegator.getCallback().handleFds(map);
    }

    public void setSystemService(ISystemServiceManager iSystemServiceManager) throws RemoteException {
        logger.info("setSystemService " + iSystemServiceManager);
        sSystemServiceManager = iSystemServiceManager;
        bindLifecycleListener(iSystemServiceManager.asBinder());
    }

    public void setUuidManager(UuidManager uuidManager) {
        Logger logger2 = logger;
        if (logger2.isInfoEnabled()) {
            logger2.info("setUuidManager uuidManager==" + uuidManager);
        }
        this.mUuidManager = uuidManager;
        if (this.mPluginLoader != null) {
            if (logger2.isInfoEnabled()) {
                logger2.info("\u66f4\u65b0mPluginLoader\u7684uuidManager");
            }
            this.mPluginLoader.setUuidManager(uuidManager);
        }
    }
}
