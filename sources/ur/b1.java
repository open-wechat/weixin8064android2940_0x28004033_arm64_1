package ur;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.network.u2;
import com.tencent.mm.plugin.appbrand.app.a2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.nb;
import yr.t3;

/* loaded from: classes9.dex */
public class b1 implements qp4.o {
    public b1(c1 c1Var) {
    }

    public void a(Context context, boolean z16) {
        Boolean bool = rg0.j1.d().f66677o;
        if (bool == null ? true : bool.booleanValue()) {
            m2.j("MicroMsg.MMAppMgr", "we are in foreground, trigger re-launch now.", null);
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                try {
                    qj.b.d(context.getApplicationContext(), 112, 1, System.currentTimeMillis() + 1000, launchIntentForPackage, eo.g0.a(1073741824), false);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.MMAppMgr", th6, "[-] Fail to set alarm.", new Object[0]);
                    m2.c();
                }
            } else {
                m2.e("MicroMsg.MMAppMgr", "failure to get launcher intent, skip re-launch logic.", null);
            }
        } else {
            m2.s("MicroMsg.MMAppMgr", "we are in background, do not re-launch app, just exit app with services remaining", null);
        }
        ((a2) ((t3) bv4.n0.c(t3.class))).ma("Tinker");
        Context context2 = a3.f181960a;
        m2.s("MicroMsg.MMAppMgr", "on kill proc: exitApplicationForTinker, pid=" + Process.myPid(), null);
        nl.g0.f312543a.d(ph5.b0.c(Integer.valueOf(Process.myPid())));
        r4 r4Var = (r4) u2.j();
        r4Var.getClass();
        r4Var.putBoolean("is_in_notify_mode", true);
        f3.b("welcome_page_show");
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).getClass();
        com.tencent.mm.booter.notification.l0.f60595a.b(-1, null);
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = false;
        backupProcessMgrExitEvent.e();
        ((f7) hp3.g.a()).getClass();
        nb.e();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).h();
        r4.H("tinker_reboot").x("last_pid", Process.myPid());
        nb.d(context2, false, z16 ? 1 : 2);
    }
}
