package kg5;

import af5.e;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.lib.service.TinkerPatchService;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.util.HashMap;
import ye5.c;
import ye5.d;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: c */
    public static b f289418c;

    /* renamed from: a */
    public final af5.b f289419a;

    /* renamed from: b */
    public final lg5.a f289420b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public b(Context context, ApplicationLike applicationLike, c cVar, d dVar, we5.c cVar2, xe5.a aVar, ue5.a aVar2, Class cls, mg5.b bVar) throws ClassNotFoundException {
        File file;
        File file2;
        rg5.b.f345916a = context;
        if (lg5.a.f298084e != null) {
            throw new RuntimeException("tinker server client is already init");
        }
        if (lg5.a.f298084e == null) {
            synchronized (ng5.a.class) {
                if (lg5.a.f298084e == null) {
                    lg5.a.f298084e = new lg5.a(bVar);
                }
            }
        }
        this.f289420b = lg5.a.f298084e;
        Application application = applicationLike.getApplication();
        if (application == null) {
            throw new TinkerRuntimeException("Context must not be null.");
        }
        boolean zIsInMainProcess = ShareTinkerInternals.isInMainProcess(application);
        String str = bf5.a.f15071a;
        String processName = ShareTinkerInternals.getProcessName(application);
        String strA = bf5.a.a(application);
        boolean zEquals = (strA == null || strA.length() == 0) ? false : processName.equals(strA);
        File patchDirectory = SharePatchFileUtil.getPatchDirectory(application);
        if (patchDirectory == null) {
            ShareTinkerLog.e("Tinker.Tinker", "patchDirectory is null!", new Object[0]);
            file = null;
            file2 = null;
        } else {
            File patchInfoFile = SharePatchFileUtil.getPatchInfoFile(patchDirectory.getAbsolutePath());
            File patchInfoLockFile = SharePatchFileUtil.getPatchInfoLockFile(patchDirectory.getAbsolutePath());
            ShareTinkerLog.w("Tinker.Tinker", "tinker patch directory: %s", patchDirectory);
            file = patchInfoFile;
            file2 = patchInfoLockFile;
        }
        int tinkerFlags = applicationLike.getTinkerFlags();
        if (cVar == null) {
            throw new TinkerRuntimeException("loadReporter must not be null.");
        }
        if (cVar2 == null) {
            throw new TinkerRuntimeException("listener must not be null.");
        }
        if (dVar == null) {
            throw new TinkerRuntimeException("patchReporter must not be null.");
        }
        Boolean boolValueOf = Boolean.valueOf(applicationLike.getTinkerLoadVerifyFlag());
        if (boolValueOf == null) {
            throw new TinkerRuntimeException("tinkerLoadVerifyFlag must not be null.");
        }
        af5.b bVar2 = new af5.b(application, tinkerFlags == -1 ? 15 : tinkerFlags, cVar, dVar, cVar2, patchDirectory, file, file2, aVar2, zIsInMainProcess, zEquals, boolValueOf.booleanValue(), null);
        if (af5.b.f2941m != null) {
            throw new TinkerRuntimeException("Tinker instance is already set.");
        }
        af5.b.f2941m = bVar2;
        Intent tinkerResultIntent = applicationLike.getTinkerResultIntent();
        af5.b.f2942n = true;
        TinkerPatchService.f202157d = aVar;
        TinkerPatchService.f202158e = cls;
        try {
            Class.forName(cls.getName());
        } catch (ClassNotFoundException e16) {
            ShareTinkerLog.printErrStackTrace("Tinker.TinkerPatchService", e16, "patch processor class not found.", new Object[0]);
        }
        ShareTinkerLog.i("Tinker.Tinker", "try to install tinker, isEnable: %b, version: %s", Boolean.valueOf(ShareTinkerInternals.isTinkerEnabled(bVar2.f2952j)), "1.9.15.2");
        if (!ShareTinkerInternals.isTinkerEnabled(bVar2.f2952j)) {
            ShareTinkerLog.e("Tinker.Tinker", "tinker is disabled", new Object[0]);
        } else {
            if (tinkerResultIntent == null) {
                throw new TinkerRuntimeException("intentResult must not be null.");
            }
            e eVar = new e();
            bVar2.f2953k = eVar;
            Context context2 = bVar2.f2943a;
            af5.b bVarC = af5.b.c(context2);
            eVar.f2967m = ShareIntentUtil.getIntentReturnCode(tinkerResultIntent);
            eVar.f2968n = ShareIntentUtil.getIntentPatchCostTime(tinkerResultIntent);
            eVar.f2959e = ShareIntentUtil.getBooleanExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_SYSTEM_OTA, false);
            String stringExtra = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_OAT_DIR);
            eVar.f2956b = stringExtra;
            eVar.f2958d = ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH.equals(stringExtra);
            boolean z16 = bVarC.f2950h;
            Integer numValueOf = Integer.valueOf(eVar.f2967m);
            String processName2 = ShareTinkerInternals.getProcessName(context2);
            Boolean boolValueOf2 = Boolean.valueOf(z16);
            Boolean boolValueOf3 = Boolean.valueOf(eVar.f2959e);
            String str2 = Build.FINGERPRINT;
            ShareTinkerLog.i("Tinker.TinkerLoadResult", "parseTinkerResult loadCode:%d, process name:%s, main process:%b, systemOTA:%b, fingerPrint:%s, oatDir:%s, useInterpretMode:%b", numValueOf, processName2, boolValueOf2, boolValueOf3, str2, eVar.f2956b, Boolean.valueOf(eVar.f2958d));
            String stringExtra2 = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_OLD_VERSION);
            String stringExtra3 = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_NEW_VERSION);
            File file3 = bVarC.f2944b;
            if (stringExtra2 != null && stringExtra3 != null) {
                if (z16) {
                    eVar.f2955a = stringExtra3;
                } else {
                    eVar.f2955a = stringExtra2;
                }
                ShareTinkerLog.i("Tinker.TinkerLoadResult", "parseTinkerResult oldVersion:%s, newVersion:%s, current:%s", stringExtra2, stringExtra3, eVar.f2955a);
                String patchVersionDirectory = SharePatchFileUtil.getPatchVersionDirectory(eVar.f2955a);
                if (!ShareTinkerInternals.isNullOrNil(patchVersionDirectory)) {
                    eVar.f2960f = new File(file3.getAbsolutePath() + "/" + patchVersionDirectory);
                    eVar.f2961g = new File(eVar.f2960f.getAbsolutePath(), SharePatchFileUtil.getPatchVersionFile(eVar.f2955a));
                    eVar.f2962h = new File(eVar.f2960f, ShareConstants.DEX_PATH);
                    eVar.f2963i = new File(eVar.f2960f, ShareConstants.SO_PATH);
                    eVar.f2964j = new File(eVar.f2960f, ShareConstants.RES_PATH);
                    eVar.f2965k = new File(eVar.f2964j, ShareConstants.RES_NAME);
                }
                new SharePatchInfo(stringExtra2, stringExtra3, ShareIntentUtil.getBooleanExtra(tinkerResultIntent, ShareIntentUtil.INTENT_IS_PROTECTED_APP, false), ShareIntentUtil.getBooleanExtra(tinkerResultIntent, ShareIntentUtil.INTENT_USE_CUSTOM_PATCH, false), "", str2, eVar.f2956b, false);
                eVar.f2957c = !stringExtra2.equals(stringExtra3);
            }
            Throwable intentPatchException = ShareIntentUtil.getIntentPatchException(tinkerResultIntent);
            c cVar3 = bVarC.f2946d;
            if (intentPatchException != null) {
                ShareTinkerLog.i("Tinker.TinkerLoadResult", "Tinker load have exception loadCode:%d", Integer.valueOf(eVar.f2967m));
                int i16 = eVar.f2967m;
                cVar3.e(intentPatchException, i16 != -25 ? i16 != -23 ? (i16 == -20 || i16 != -14) ? -1 : -2 : -3 : -4);
            } else {
                int i17 = eVar.f2967m;
                if (i17 == -10000) {
                    ShareTinkerLog.e("Tinker.TinkerLoadResult", "can't get the right intent return code", new Object[0]);
                    throw new TinkerRuntimeException("can't get the right intent return code");
                }
                if (i17 == -24) {
                    File file4 = eVar.f2965k;
                    if (file4 == null) {
                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "resource file md5 mismatch, but patch resource file not found!", new Object[0]);
                        throw new TinkerRuntimeException("resource file md5 mismatch, but patch resource file not found!");
                    }
                    ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch resource file md5 is mismatch: %s", file4.getAbsolutePath());
                    cVar3.d(eVar.f2965k, 6);
                } else if (i17 != -22) {
                    if (i17 != -21) {
                        File file5 = bVarC.f2948f;
                        switch (i17) {
                            case -19:
                                ShareTinkerLog.i("Tinker.TinkerLoadResult", "rewrite patch info file corrupted", new Object[0]);
                                cVar3.g(stringExtra2, stringExtra3, file5);
                                break;
                            case -18:
                                String stringExtra4 = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_MISSING_LIB_PATH);
                                if (stringExtra4 == null) {
                                    ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch lib file not found, but path is null!!!!", new Object[0]);
                                    throw new TinkerRuntimeException("patch lib file not found, but path is null!!!!");
                                }
                                ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch lib file not found:%s", stringExtra4);
                                cVar3.f(new File(stringExtra4), 5, false);
                                break;
                            case -17:
                                if (eVar.f2960f == null) {
                                    ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch lib file directory not found, warning why the path is null!!!!", new Object[0]);
                                    throw new TinkerRuntimeException("patch lib file directory not found, warning why the path is null!!!!");
                                }
                                ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch lib file directory not found:%s", eVar.f2963i.getAbsolutePath());
                                cVar3.f(eVar.f2963i, 5, true);
                                break;
                            case -16:
                                cVar3.b(2, ShareIntentUtil.getIntentInterpretException(tinkerResultIntent));
                                break;
                            case -15:
                                cVar3.b(1, ShareIntentUtil.getIntentInterpretException(tinkerResultIntent));
                                break;
                            default:
                                switch (i17) {
                                    case -13:
                                        String stringExtra5 = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_MISMATCH_DEX_PATH);
                                        if (stringExtra5 == null) {
                                            ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex file md5 is mismatch, but path is null!!!!", new Object[0]);
                                            throw new TinkerRuntimeException("patch dex file md5 is mismatch, but path is null!!!!");
                                        }
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex file md5 is mismatch: %s", stringExtra5);
                                        cVar3.d(new File(stringExtra5), 3);
                                        break;
                                    case -12:
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex load fail, classloader is null", new Object[0]);
                                        break;
                                    case -11:
                                        String stringExtra6 = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_MISSING_DEX_PATH);
                                        if (stringExtra6 == null) {
                                            ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex opt file not found, but path is null!!!!", new Object[0]);
                                            throw new TinkerRuntimeException("patch dex opt file not found, but path is null!!!!");
                                        }
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex opt file not found:%s", stringExtra6);
                                        cVar3.f(new File(stringExtra6), 4, false);
                                        break;
                                    case -10:
                                        String stringExtra7 = ShareIntentUtil.getStringExtra(tinkerResultIntent, ShareIntentUtil.INTENT_PATCH_MISSING_DEX_PATH);
                                        if (stringExtra7 == null) {
                                            ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex file not found, but path is null!!!!", new Object[0]);
                                            throw new TinkerRuntimeException("patch dex file not found, but path is null!!!!");
                                        }
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex file not found:%s", stringExtra7);
                                        cVar3.f(new File(stringExtra7), 3, false);
                                        break;
                                    case -9:
                                        File file6 = eVar.f2962h;
                                        if (file6 == null) {
                                            ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex file directory not found, warning why the path is null!!!!", new Object[0]);
                                            throw new TinkerRuntimeException("patch dex file directory not found, warning why the path is null!!!!");
                                        }
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch dex file directory not found:%s", file6.getAbsolutePath());
                                        cVar3.f(eVar.f2962h, 3, true);
                                        break;
                                    case -8:
                                        ShareTinkerLog.i("Tinker.TinkerLoadResult", "patch package check fail", new Object[0]);
                                        if (eVar.f2961g == null) {
                                            throw new TinkerRuntimeException("error patch package check fail , but file is null");
                                        }
                                        cVar3.a(eVar.f2961g, tinkerResultIntent.getIntExtra(ShareIntentUtil.INTENT_PATCH_PACKAGE_PATCH_CHECK, ShareConstants.ERROR_LOAD_GET_INTENT_FAIL));
                                        break;
                                    case -7:
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch version file not found, current version:%s", eVar.f2955a);
                                        File file7 = eVar.f2961g;
                                        if (file7 == null) {
                                            throw new TinkerRuntimeException("error load patch version file not exist, but file is null");
                                        }
                                        cVar3.f(file7, 1, false);
                                        break;
                                    case -6:
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch version directory not found, current version:%s", eVar.f2955a);
                                        cVar3.f(eVar.f2960f, 1, true);
                                        break;
                                    case -5:
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "path info blank, wait main process to restart", new Object[0]);
                                        break;
                                    case -4:
                                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "path info corrupted", new Object[0]);
                                        cVar3.g(stringExtra2, stringExtra3, file5);
                                        break;
                                    case -3:
                                    case -2:
                                        ShareTinkerLog.w("Tinker.TinkerLoadResult", "can't find patch file, is ok, just return", new Object[0]);
                                        break;
                                    case -1:
                                        ShareTinkerLog.w("Tinker.TinkerLoadResult", "tinker is disable, just return", new Object[0]);
                                        break;
                                    case 0:
                                        ShareTinkerLog.i("Tinker.TinkerLoadResult", "oh yeah, tinker load all success", new Object[0]);
                                        bVarC.f2954l = true;
                                        ShareIntentUtil.getIntentPatchDexPaths(tinkerResultIntent);
                                        ShareIntentUtil.getIntentPatchLibsPaths(tinkerResultIntent);
                                        eVar.f2966l = ShareIntentUtil.getIntentPackageConfig(tinkerResultIntent);
                                        if (eVar.f2958d) {
                                            cVar3.b(0, null);
                                        }
                                        if (z16 && eVar.f2957c) {
                                            cVar3.i(stringExtra2, stringExtra3, file3, eVar.f2960f.getName());
                                            break;
                                        }
                                        break;
                                }
                        }
                    } else {
                        if (eVar.f2960f == null) {
                            ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch resource file directory not found, warning why the path is null!!!!", new Object[0]);
                            throw new TinkerRuntimeException("patch resource file directory not found, warning why the path is null!!!!");
                        }
                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch resource file directory not found:%s", eVar.f2964j.getAbsolutePath());
                        cVar3.f(eVar.f2964j, 6, true);
                    }
                } else {
                    if (eVar.f2960f == null) {
                        ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch resource file not found, warning why the path is null!!!!", new Object[0]);
                        throw new TinkerRuntimeException("patch resource file not found, warning why the path is null!!!!");
                    }
                    ShareTinkerLog.e("Tinker.TinkerLoadResult", "patch resource file not found:%s", eVar.f2965k.getAbsolutePath());
                    cVar3.f(eVar.f2965k, 6, false);
                }
            }
            e eVar2 = bVar2.f2953k;
            bVar2.f2946d.c(bVar2.f2944b, eVar2.f2967m, eVar2.f2968n);
            if (!bVar2.f2954l) {
                ShareTinkerLog.w("Tinker.Tinker", "tinker load fail!", new Object[0]);
            }
        }
        this.f289419a = bVar2;
    }

    public static b b(b bVar) {
        if (bVar == null) {
            throw new TinkerRuntimeException("TinkerClient init, tinkerClient should not be null.");
        }
        if (f289418c != null) {
            throw new TinkerRuntimeException("TinkerClient instance is already set.");
        }
        f289418c = bVar;
        return bVar;
    }

    public static b e() {
        b bVar = f289418c;
        if (bVar != null) {
            return bVar;
        }
        throw new TinkerRuntimeException("you must init TinkerClient sdk first");
    }

    public b a(boolean z16) {
        af5.b bVar;
        if (this.f289420b == null || (bVar = this.f289419a) == null) {
            ShareTinkerLog.v("Tinker.TinkerClient", "fetchPatchUpdate, tinkerServerClient or tinkerClient is null, just return", new Object[0]);
            return f289418c;
        }
        Context contextA = rg5.b.a();
        if (!((contextA.checkSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) && (contextA.checkSelfPermission("android.permission.INTERNET") == 0))) {
            ShareTinkerLog.v("Tinker.TinkerClient", "fetchPatchUpdate, permission refuse, you must access INTERNET and ACCESS_NETWORK_STATE permission first", new Object[0]);
            return f289418c;
        }
        if (!ShareTinkerInternals.isTinkerEnabled(bVar.f2952j) || !ShareTinkerInternals.isTinkerEnableWithSharedPreferences(contextA)) {
            ShareTinkerLog.v("Tinker.TinkerClient", "fetchPatchUpdate, tinker is disable, just return", new Object[0]);
            return f289418c;
        }
        if (bVar.f2950h) {
            Looper.getMainLooper();
            Looper.myQueue().addIdleHandler(new a(this, z16));
        }
        return f289418c;
    }

    public b c(int i16) {
        lg5.a aVar = this.f289420b;
        if (aVar == null) {
            ShareTinkerLog.v("Tinker.TinkerClient", "setFetchPatchIntervalByHours, tinkerServerClient == null, just return", new Object[0]);
            return f289418c;
        }
        ShareTinkerLog.v("Tinker.TinkerClient", "setFetchPatchIntervalByHours to %d hours", Integer.valueOf(i16));
        aVar.getClass();
        long j16 = i16;
        if (j16 == -1) {
            ShareTinkerLog.v("Tinker.ServerClient", "Warning, disableFetchPatchUpdate", new Object[0]);
            rg5.b.a().getSharedPreferences("patch_server_config", 0).edit().putLong("fetch_patch_last_check", -1L).commit();
        } else {
            if (i16 < 0 || i16 > 24) {
                throw new TinkerRuntimeException("hours must be between 0 and 24");
            }
            aVar.f298086b = j16 * 3600 * 1000;
        }
        return f289418c;
    }

    public b d(String str, String str2) {
        lg5.a aVar = this.f289420b;
        if (aVar == null) {
            ShareTinkerLog.v("Tinker.TinkerClient", "setPatchCondition, tinkerServerClient == null, just return", new Object[0]);
            return f289418c;
        }
        ShareTinkerLog.v("Tinker.TinkerClient", "setPatchCondition %s with value %s", str, str2);
        ((HashMap) aVar.f298087c.f311199a.f319485a).put(str, str2);
        return f289418c;
    }
}
