package ky2;

import android.content.Context;
import android.os.Process;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class m extends ye5.a {
    @Override // ye5.a, ye5.c
    public void a(File file, int i16) throws IOException {
        super.a(file, i16);
        boolean z16 = a3.f181963d;
        m2.j("Tinker.HotPatchReportHelper", "hp_report package check failed, error = %d", Integer.valueOf(i16));
        if (z16) {
            g0.INSTANCE.idkeyStat(338L, 170L, 1L, false);
        }
        switch (i16) {
            case -8:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, 186, false);
                break;
            case -7:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, 176, false);
                break;
            case -6:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, 175, false);
                break;
            case -5:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, 174, false);
                break;
            case -4:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, e41.t.CTRL_INDEX, false);
                break;
            case -3:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, 172, false);
                break;
            case -2:
                g0.INSTANCE.x(338, 107, 182, false);
                break;
            case -1:
                g0.INSTANCE.x(338, x61.r.CTRL_INDEX, 171, false);
                break;
        }
    }

    @Override // ye5.a, ye5.c
    public void b(int i16, Throwable th6) {
        ShareTinkerLog.v("Tinker.TinkerPatchLoadReporter", "patch loadReporter onLoadInterpret: type: %d, throwable: %s", Integer.valueOf(i16), th6);
        if (i16 == 0) {
            ShareTinkerLog.v("Tinker.TinkerPatchLoadReporter", "patch loadReporter onLoadInterpret ok", new Object[0]);
        } else if (i16 == 1) {
            ShareTinkerLog.v("Tinker.TinkerPatchLoadReporter", "patch loadReporter onLoadInterpret fail, can get instruction set from existed oat file", new Object[0]);
        } else if (i16 == 2) {
            ShareTinkerLog.v("Tinker.TinkerPatchLoadReporter", "patch loadReporter onLoadInterpret fail, command line to interpret return error", new Object[0]);
        }
        new h(this.f435259a, new k(this), 6000L);
        if (i16 == 0) {
            g0.INSTANCE.idkeyStat(338L, 193L, 1L, false);
            return;
        }
        if (i16 == 1) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(338L, 191L, 1L, false);
            g0Var.i("Tinker", "Tinker Exception:interpret occur instruction exception " + x8.H(th6, true), null);
            return;
        }
        if (i16 != 2) {
            return;
        }
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.idkeyStat(338L, 192L, 1L, false);
        g0Var2.i("Tinker", "Tinker Exception:interpret occur command exception " + x8.H(th6, true), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    @Override // ye5.a, ye5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.io.File r18, int r19, long r20) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.m.c(java.io.File, int, long):void");
    }

    @Override // ye5.a, ye5.c
    public void d(File file, int i16) throws IOException {
        super.d(file, i16);
        if (i16 == 3) {
            g0.INSTANCE.idkeyStat(338L, 162L, 1L, false);
        } else if (i16 == 5) {
            g0.INSTANCE.idkeyStat(338L, 163L, 1L, false);
        } else {
            if (i16 != 6) {
                return;
            }
            g0.INSTANCE.idkeyStat(338L, 185L, 1L, false);
        }
    }

    @Override // ye5.a, ye5.c
    public void e(Throwable th6, int i16) throws Throwable {
        super.e(th6, i16);
        String message = th6.getMessage();
        if (message == null) {
            message = "";
        }
        String str = message;
        boolean z16 = false;
        if (i16 == -4) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(338L, 188L, 1L, false);
            g0Var.c(30353, com.tencent.mm.sdk.platformtools.z.f182620e, 10, 0, 0, com.tencent.mm.app.z.f51272c, "", hy2.q.e(th6.getStackTrace()), str, "", 188);
        } else if (i16 != -3) {
            if (i16 != -2) {
                if (i16 == -1) {
                    g0 g0Var2 = g0.INSTANCE;
                    g0Var2.idkeyStat(338L, 160L, 1L, false);
                    g0Var2.c(30353, com.tencent.mm.sdk.platformtools.z.f182620e, 10, 0, 0, com.tencent.mm.app.z.f51272c, "", hy2.q.e(th6.getStackTrace()), str, "", 160);
                }
            } else if (str.contains(ShareConstants.CHECK_DEX_INSTALL_FAIL)) {
                g0 g0Var3 = g0.INSTANCE;
                g0Var3.idkeyStat(338L, 189L, 1L, false);
                g0Var3.c(30353, com.tencent.mm.sdk.platformtools.z.f182620e, 10, 0, 0, com.tencent.mm.app.z.f51272c, "", hy2.q.e(th6.getStackTrace()), str, "", 189);
                m2.j("Tinker.HotPatchReportHelper", "tinker dex check fail:" + th6.getMessage(), null);
                z16 = true;
            } else {
                g0 g0Var4 = g0.INSTANCE;
                g0Var4.idkeyStat(338L, 161L, 1L, false);
                g0Var4.c(30353, com.tencent.mm.sdk.platformtools.z.f182620e, 10, 0, 0, com.tencent.mm.app.z.f51272c, "", hy2.q.e(th6.getStackTrace()), str, "", 161);
                m2.e("Tinker.HotPatchReportHelper", "tinker dex reflect fail:" + th6.getMessage(), null);
            }
        } else if (str.contains(ShareConstants.CHECK_RES_INSTALL_FAIL)) {
            g0 g0Var5 = g0.INSTANCE;
            g0Var5.idkeyStat(338L, 190L, 1L, false);
            g0Var5.c(30353, com.tencent.mm.sdk.platformtools.z.f182620e, 10, 0, 0, com.tencent.mm.app.z.f51272c, "", hy2.q.e(th6.getStackTrace()), str, "", 190);
            z16 = true;
        } else {
            g0 g0Var6 = g0.INSTANCE;
            g0Var6.idkeyStat(338L, 184L, 1L, false);
            g0Var6.c(30353, com.tencent.mm.sdk.platformtools.z.f182620e, 10, 0, 0, com.tencent.mm.app.z.f51272c, "", hy2.q.e(th6.getStackTrace()), str, "", 184);
        }
        if (z16) {
            return;
        }
        String strH = x8.H(th6, true);
        if (i16 == -4) {
            Context context = a3.f181960a;
            String strCheckTinkerLastUncaughtCrash = SharePatchFileUtil.checkTinkerLastUncaughtCrash(context);
            if (!ShareTinkerInternals.isNullOrNil(strCheckTinkerLastUncaughtCrash)) {
                strH = "tinker checkSafeModeCount fail:\n" + strCheckTinkerLastUncaughtCrash;
                SharePatchFileUtil.safeDeleteFile(SharePatchFileUtil.getPatchLastCrashFile(context));
            }
        }
        g0.INSTANCE.i("Tinker", "Tinker Exception:load tinker occur exception " + strH, null);
    }

    @Override // ye5.a, ye5.c
    public void f(File file, int i16, boolean z16) throws IOException {
        ShareTinkerLog.v("Tinker.TinkerPatchLoadReporter", "patch loadReporter onLoadFileNotFound: patch file not found: %s, fileType:%d, isDirectory:%b", file.getAbsolutePath(), Integer.valueOf(i16), Boolean.valueOf(z16));
        switch (i16) {
            case 1:
                g0.INSTANCE.idkeyStat(338L, 166L, 1L, false);
                break;
            case 2:
                g0.INSTANCE.idkeyStat(338L, 167L, 1L, false);
                break;
            case 3:
                g0.INSTANCE.idkeyStat(338L, 164L, 1L, false);
                break;
            case 4:
                g0.INSTANCE.idkeyStat(338L, 183L, 1L, false);
                break;
            case 5:
                g0.INSTANCE.idkeyStat(338L, 165L, 1L, false);
                break;
            case 6:
                g0.INSTANCE.idkeyStat(338L, 187L, 1L, false);
                break;
        }
        if (ShareTinkerInternals.isInMainProcess(this.f435259a)) {
            ShareTinkerLog.v("Tinker.TinkerPatchLoadReporter", "Patch file '%s' was lost, mark remove current patch and kill main proces.", file);
            j();
            int iMyPid = Process.myPid();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMyPid));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/hp/tinker/TinkerPatchLoadReporter", "onLoadFileNotFound", "(Ljava/io/File;IZ)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/plugin/hp/tinker/TinkerPatchLoadReporter", "onLoadFileNotFound", "(Ljava/io/File;IZ)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        }
    }

    @Override // ye5.a, ye5.c
    public void g(String str, String str2, File file) throws IOException {
        super.g(str, str2, file);
        g0.INSTANCE.idkeyStat(338L, 168L, 1L, false);
    }

    @Override // ye5.a, ye5.c
    public void h(File file, int i16) {
        super.h(file, i16);
        if (i16 == -26 || i16 == -5) {
            Context context = this.f435259a;
            ShareTinkerInternals.setTinkerDisableWithSharedPreferences(context);
            af5.b.c(context).f2952j = 0;
        }
        m2.j("Tinker.HotPatchReportHelper", "hp_report try to apply hotpatch fail", null);
        switch (i16) {
            case -26:
                g0.INSTANCE.idkeyStat(338L, 83L, 1L, false);
                break;
            case -25:
                g0.INSTANCE.idkeyStat(338L, 82L, 1L, false);
                break;
            case -24:
                g0.INSTANCE.idkeyStat(338L, 81L, 1L, false);
                break;
            case -23:
                g0.INSTANCE.idkeyStat(338L, 79L, 1L, false);
                break;
            case -22:
                g0.INSTANCE.idkeyStat(338L, 80L, 1L, false);
                break;
            case -21:
                g0.INSTANCE.idkeyStat(338L, 77L, 1L, false);
                break;
            case -20:
                g0.INSTANCE.idkeyStat(338L, 76L, 1L, false);
                break;
            default:
                switch (i16) {
                    case -7:
                        g0.INSTANCE.idkeyStat(338L, 84L, 1L, false);
                        break;
                    case -6:
                        g0.INSTANCE.idkeyStat(338L, 78L, 1L, false);
                        break;
                    case -5:
                        g0.INSTANCE.idkeyStat(338L, 85L, 1L, false);
                        break;
                    case -4:
                        g0.INSTANCE.idkeyStat(338L, 74L, 1L, false);
                        break;
                    case -3:
                        g0.INSTANCE.idkeyStat(338L, 73L, 1L, false);
                        break;
                    case -2:
                        g0.INSTANCE.idkeyStat(338L, 75L, 1L, false);
                        break;
                    case -1:
                        g0.INSTANCE.idkeyStat(338L, 72L, 1L, false);
                        break;
                }
        }
    }

    @Override // ye5.a, ye5.c
    public void i(String str, String str2, File file, String str3) throws Throwable {
        super.i(str, str2, file, str3);
        g0.INSTANCE.idkeyStat(338L, 5L, 1L, false);
    }
}
