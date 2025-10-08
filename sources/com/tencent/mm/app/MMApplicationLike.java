package com.tencent.mm.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.entry.DefaultApplicationLike;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class MMApplicationLike extends DefaultApplicationLike {
    private static final String TAG = "MicroMsg.MMApplicationLike";
    private static final MMApplicationLike[] sSafeguardInstance = {null};
    private byte _hellAccFlag_;
    private final qd0.b[] mFuses;
    private os4.a mStartupRoutine;

    public MMApplicationLike(android.app.Application application, int i16, boolean z16, long j16, long j17, Intent intent) {
        super(application, i16, z16, j16, j17, intent);
        this.mStartupRoutine = null;
        this.mFuses = new qd0.b[]{new qd0.d(), new qd0.a(), new qd0.c(), new qd0.e()};
    }

    private int checkFusesBeforeStartup() {
        qd0.b[] bVarArr;
        if ((Build.VERSION.SDK_INT >= 28 && Process.isIsolated()) || (bVarArr = this.mFuses) == null) {
            return 0;
        }
        for (qd0.b bVar : bVarArr) {
            bVar.getClass();
            int iA = bVar.a(this);
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }

    private os4.a createStartupRoutine() {
        h5 h5VarA = h5.a(getApplication());
        if (h5VarA == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return new os4.i();
        }
        int iOrdinal = h5VarA.f50855g.ordinal();
        if (iOrdinal == 0) {
            return new os4.o();
        }
        if (iOrdinal == 1) {
            return new os4.i();
        }
        if (iOrdinal == 2) {
            return new os4.r();
        }
        throw new IllegalStateException("Should not be here.");
    }

    private String getPatchedNativeLibsPath(String str) {
        try {
            return new File(new File(SharePatchFileUtil.getPatchDirectory(z.f51270a.getApplication()).getAbsolutePath(), SharePatchFileUtil.getPatchVersionDirectory(af5.c.b(z.f51270a))).getAbsolutePath() + "/lib/lib/" + str).getAbsolutePath();
        } catch (Throwable th6) {
            ShareTinkerLog.printErrStackTrace(TAG, th6, "[-] Fail to get patched native libs path.", new Object[0]);
            return null;
        }
    }

    private void hackResourcesKeyForTinkerPatch() {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "hackResourcesKeyForTinkerPatch", null);
        if (Build.VERSION.SDK_INT < 35) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "hackResourcesKeyForTinkerPatch Build.VERSION.SDK_INT < 35", null);
            return;
        }
        if (!af5.c.c(z.f51270a)) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "hackResourcesKeyForTinkerPatch isTinkerLoadSuccess = false", null);
            return;
        }
        try {
            Class<?> cls = Class.forName("android.app.ResourcesManager");
            Map map = (Map) ShareReflectUtil.findField(cls, "mResourceImpls").get(ShareReflectUtil.findMethod(cls, "getInstance", (Class<?>[]) new Class[0]).invoke(null, new Object[0]));
            if (map == null) {
                com.tencent.mm.sdk.platformtools.m2.j(TAG, "hackResourcesKeyForTinkerPatch resourceImpls == null", null);
                return;
            }
            File patchDirectory = SharePatchFileUtil.getPatchDirectory(getApplication().getBaseContext());
            String str = new File(patchDirectory, SharePatchFileUtil.getPatchVersionDirectory(SharePatchInfo.readAndCheckPropertyWithLock(SharePatchFileUtil.getPatchInfoFile(patchDirectory.getAbsolutePath()), SharePatchFileUtil.getPatchInfoLockFile(patchDirectory.getAbsolutePath())).newVersion)).getAbsolutePath() + "/res/resources.apk";
            Iterator it = map.entrySet().iterator();
            Field fieldFindField = null;
            while (it.hasNext()) {
                Object key = ((Map.Entry) it.next()).getKey();
                if (key != null) {
                    if (fieldFindField == null) {
                        fieldFindField = ShareReflectUtil.findField(key.getClass(), "mResDir");
                        fieldFindField.setAccessible(true);
                    }
                    String str2 = (String) fieldFindField.get(key);
                    if (str2 != null && isBaseResDir(str2)) {
                        fieldFindField.set(key, str);
                        com.tencent.mm.sdk.platformtools.m2.j(TAG, "ResourceKey: " + key, null);
                        com.tencent.mm.sdk.platformtools.m2.j(TAG, "Override: " + str2 + " -> " + str, null);
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(TAG, th6, "Hack resources failed.", new Object[0]);
        }
    }

    private void installPatchedSoForDebugUse() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            ClassLoader classLoader = z.f51270a.getApplication().getClassLoader();
            File file = new File(SharePatchFileUtil.getPatchDirectory(z.f51270a.getApplication()) + "/debug_lib");
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    return;
                }
            } else if (!file.mkdirs() || !file.exists()) {
                return;
            }
            try {
                Method declaredMethod = ve5.c.class.getDeclaredMethod("b", ClassLoader.class, File.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, classLoader, file);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e16) {
                e16.getMessage();
            }
        } catch (SecurityException e17) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, "e: " + e17, null);
        }
    }

    private void installPatchedSoPathOnDemand() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ApplicationLike applicationLike = z.f51270a;
        if (applicationLike == null || applicationLike.getApplication() == null) {
            throw new TinkerRuntimeException("tinkerApplication is null");
        }
        if (ShareTinkerInternals.isTinkerEnabledForNativeLib(applicationLike.getTinkerFlags()) && af5.c.c(z.f51270a)) {
            if (vj0.a.f383349i) {
                String patchedNativeLibsPath = getPatchedNativeLibsPath("arm64-v8a");
                if (!TextUtils.isEmpty(patchedNativeLibsPath)) {
                    eo.d0.c(patchedNativeLibsPath);
                }
                ve5.c.a(z.f51270a, "arm64-v8a");
                return;
            }
            String patchedNativeLibsPath2 = getPatchedNativeLibsPath("armeabi-v7a");
            if (!TextUtils.isEmpty(patchedNativeLibsPath2)) {
                eo.d0.c(patchedNativeLibsPath2);
            }
            String patchedNativeLibsPath3 = getPatchedNativeLibsPath("armeabi");
            if (!TextUtils.isEmpty(patchedNativeLibsPath3)) {
                eo.d0.c(patchedNativeLibsPath3);
            }
            ve5.c.a(z.f51270a, "armeabi-v7a");
            ve5.c.a(z.f51270a, "armeabi");
        }
    }

    private boolean isBaseResDir(String str) {
        return str.contains(getApplication().getPackageName()) && str.endsWith("/base.apk");
    }

    private void setNewVersionMark() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(vj0.b.e(), "new_nowver_" + z.f51272c + "_.rec");
        File file2 = new File(vj0.b.e(), "nowver_recs/new_nowver_" + z.f51272c + "_.rec");
        if (file.exists()) {
            try {
                File parentFile = file2.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdir();
                }
                file.renameTo(file2);
            } catch (Throwable th6) {
                b5.d(TAG, th6, "[-] Fail to move old record file, regard as new version.", new Object[0]);
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
        }
        String strTrim = "";
        if (file2.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file2));
                try {
                    strTrim = bufferedReader.readLine().trim();
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th7) {
                b5.d(TAG, th7, "[-] Fail to read previous client version, regard as new version.", new Object[0]);
            }
        } else {
            File parentFile2 = file2.getParentFile();
            if (parentFile2 != null && !parentFile2.exists()) {
                parentFile2.mkdirs();
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        String str = com.tencent.mm.sdk.platformtools.z.f182622g;
        if (!str.equals(strTrim)) {
            com.tencent.mm.sdk.platformtools.a3.f181963d = true;
            try {
                PrintWriter printWriter = new PrintWriter(new FileWriter(file2));
                try {
                    printWriter.print(str);
                    printWriter.close();
                } finally {
                }
            } catch (Throwable th8) {
                b5.d(TAG, th8, "[-] Fail to store current client version.", new Object[0]);
            }
        }
        b5.e(TAG, "[+] setNewVersionMark called, load cost: %s, store cost: %s", Long.valueOf(jElapsedRealtime2 - jElapsedRealtime), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
    }

    private void setPatchRev() {
        try {
            if (getApplication() == null) {
                throw new TinkerRuntimeException("tinkerApplication is null");
            }
            Intent tinkerResultIntent = getTinkerResultIntent();
            HashMap<String, String> intentPackageConfig = null;
            if (tinkerResultIntent != null && ShareIntentUtil.getIntentReturnCode(tinkerResultIntent) == 0) {
                intentPackageConfig = ShareIntentUtil.getIntentPackageConfig(tinkerResultIntent);
            }
            if (intentPackageConfig != null) {
                vj0.a.f383348h = intentPackageConfig.get("patch.rev");
                vj0.a.f383351k = intentPackageConfig.get(ShareConstants.NEW_TINKER_ID);
                com.tencent.mm.sdk.platformtools.m2.s(TAG, "application set patch rev:%s patch tinkerId:%s ", vj0.a.f383348h, vj0.a.f383351k);
            }
        } catch (Throwable th6) {
            b5.d(TAG, th6, "[-] Fail to set patch rev.", new Object[0]);
        }
    }

    @Override // com.tencent.tinker.entry.ApplicationLike
    public AssetManager getAssets(AssetManager assetManager) {
        return com.tencent.mm.sdk.platformtools.a3.f181964e == null ? assetManager : com.tencent.mm.sdk.platformtools.a3.f181964e.getAssets();
    }

    @Override // com.tencent.tinker.entry.ApplicationLike
    public Resources getResources(Resources resources) {
        return com.tencent.mm.sdk.platformtools.a3.f181964e == null ? resources : com.tencent.mm.sdk.platformtools.a3.f181964e;
    }

    @Override // com.tencent.tinker.entry.ApplicationLike
    public int mzNightModeUseOf() {
        return 0;
    }

    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onBaseContextAttached(Context context) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (safeguard()) {
            return;
        }
        android.app.Application application = getApplication();
        super.onBaseContextAttached(context);
        z.f51270a = this;
        r5.a(application);
        setPatchRev();
        com.tencent.mm.sdk.platformtools.m2.f182328a = 0;
        com.tencent.mm.sdk.platformtools.a3.x(application);
        com.tencent.mm.sdk.platformtools.a3.f181961b = context.getPackageName();
        com.tencent.mm.sdk.platformtools.a3.f181962c = false;
        z.f51271b = getApplicationStartMillisTime();
        z.f51272c = v55.u0.a(application);
        MMCrashReportContents.f50613q.e(z.f51272c);
        MMBugReportContents.f50581j.f50656n.e(z.f51272c);
        g6 g6Var = g6.INSTANCE;
        g6Var.e(this, s2.INSTANCE);
        g6Var.h(f6.UNTIL_TINKER_LOADED);
        setNewVersionMark();
        installPatchedSoPathOnDemand();
        zq.f2 f2Var = zq.f2.INSTANCE;
        r0 r0Var = r0.INSTANCE;
        zq.h[] hVarArr = zq.g.f446837a;
        if (hVarArr[0] == null) {
            synchronized (hVarArr) {
                if (hVarArr[0] == null) {
                    zq.g.f446839c = application;
                    hVarArr[0] = f2Var;
                    zq.g.f446838b = r0Var;
                }
            }
        }
        bv4.n0.d(application, (bv4.y) q0.f51118e.b(), r0Var);
        int iCheckFusesBeforeStartup = checkFusesBeforeStartup();
        if (iCheckFusesBeforeStartup != 1) {
            if (iCheckFusesBeforeStartup == 2) {
                int iMyPid = Process.myPid();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iMyPid));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/app/MMApplicationLike", "onBaseContextAttached", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/app/MMApplicationLike", "onBaseContextAttached", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            }
            hackResourcesKeyForTinkerPatch();
            os4.a aVarCreateStartupRoutine = createStartupRoutine();
            this.mStartupRoutine = aVarCreateStartupRoutine;
            aVarCreateStartupRoutine.d(this);
            g6Var.h(f6.UNTIL_ON_BASE_CONTEXT_ATTACHED_END);
        }
    }

    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        os4.a aVar = this.mStartupRoutine;
        if (aVar != null) {
            aVar.getClass();
            zq.g.b(sg0.q.class, new os4.f(aVar, this, configuration));
        }
    }

    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onCreate() {
        super.onCreate();
        os4.a aVar = this.mStartupRoutine;
        if (aVar != null) {
            aVar.c(this);
        }
        g6.INSTANCE.h(f6.UNTIL_APPLICATION_ON_CREATE_END);
    }

    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onLowMemory() {
        super.onLowMemory();
        os4.a aVar = this.mStartupRoutine;
        if (aVar != null) {
            aVar.getClass();
            zq.g.b(sg0.q.class, new os4.g(aVar, this));
        }
    }

    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onTerminate() {
        super.onTerminate();
        os4.a aVar = this.mStartupRoutine;
        if (aVar != null) {
            aVar.getClass();
            zq.g.b(sg0.q.class, new os4.e(aVar, this));
        }
    }

    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onTrimMemory(int i16) {
        super.onTrimMemory(i16);
        os4.a aVar = this.mStartupRoutine;
        if (aVar != null) {
            aVar.getClass();
            zq.g.b(sg0.q.class, new os4.h(aVar, this, i16));
        }
    }

    public boolean safeguard() {
        MMApplicationLike[] mMApplicationLikeArr = sSafeguardInstance;
        synchronized (mMApplicationLikeArr) {
            MMApplicationLike mMApplicationLike = mMApplicationLikeArr[0];
            if (mMApplicationLike != this) {
                if (mMApplicationLike != null) {
                    return true;
                }
                mMApplicationLikeArr[0] = this;
            }
            return false;
        }
    }
}
