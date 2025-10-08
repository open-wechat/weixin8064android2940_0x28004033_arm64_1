package rs4;

import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.e1;

/* loaded from: classes11.dex */
public class m implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppUpdaterUI f349304a;

    public m(AppUpdaterUI appUpdaterUI) {
        this.f349304a = appUpdaterUI;
    }

    @Override // rs4.n0
    public void a(int i16, int i17) {
        int i18 = (int) (i16 <= 0 ? 0L : (i17 * 100) / i16);
        AppUpdaterUI appUpdaterUI = this.f349304a;
        if (i18 == 100) {
            appUpdaterUI.f181836g.setText(appUpdaterUI.getString(R.string.k3b));
            return;
        }
        appUpdaterUI.f181836g.setText(appUpdaterUI.getString(R.string.k3_) + i18 + "%");
    }

    @Override // rs4.n0
    public void b(String str) {
        AppUpdaterUI appUpdaterUI = this.f349304a;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = appUpdaterUI.f181835f;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        if (appUpdaterUI.isFinishing() || str == null) {
            return;
        }
        appUpdaterUI.getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.idkeyStat(405L, 70L, 1L, true);
        if (appUpdaterUI.f181837h.f349359u) {
            g0Var2.idkeyStat(614L, 50L, 1L, false);
        }
        new q3().postDelayed(new s(appUpdaterUI, str), 300L);
        appUpdaterUI.f181836g.setEnabled(false);
    }

    @Override // rs4.n0
    public void c() {
        AppUpdaterUI appUpdaterUI = this.f349304a;
        if (appUpdaterUI.isFinishing()) {
            return;
        }
        appUpdaterUI.f181836g.setText(R.string.k3_);
        appUpdaterUI.f181836g.setEnabled(false);
    }

    @Override // rs4.n0
    public void f() {
        AppUpdaterUI appUpdaterUI = this.f349304a;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = appUpdaterUI.f181835f;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        if (appUpdaterUI.isFinishing()) {
            return;
        }
        appUpdaterUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 66L, 1L, true);
        e1.F(appUpdaterUI, appUpdaterUI.getString(R.string.k3f), appUpdaterUI.getString(R.string.f46545yv), true, new v(appUpdaterUI)).setOnCancelListener(new h(appUpdaterUI));
    }

    @Override // rs4.n0
    public void h(com.tencent.mm.sandbox.monitor.l lVar) {
        AppUpdaterUI appUpdaterUI = this.f349304a;
        if (appUpdaterUI.isFinishing()) {
            return;
        }
        if (!(lVar instanceof g0)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 69L, 1L, true);
            e1.n(appUpdaterUI, R.string.k38, R.string.f46545yv, new f(this), new g(this));
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(405L, 67L, 1L, true);
        m2.e("MicroMsg.AppUpdaterUI", "download package from cdn error. switch to webserver", null);
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = appUpdaterUI.f181835f;
        if (g0Var2 != null) {
            g0Var2.s(appUpdaterUI.getString(R.string.fdz, appUpdaterUI.f181837h.f349347i, appUpdaterUI.getString(R.string.k37), x8.e0(appUpdaterUI.f181837h.f349350l)));
        }
        if (appUpdaterUI.f181837h.f349354p) {
            g0Var.idkeyStat(405L, 68L, 1L, true);
            com.tencent.mm.ui.widget.dialog.g0 g0VarF = e1.F(appUpdaterUI, appUpdaterUI.getString(R.string.fdy, x8.e0(appUpdaterUI.f181837h.f349350l)), appUpdaterUI.getString(R.string.f46545yv), true, new t(appUpdaterUI, lVar));
            g0VarF.setOnCancelListener(new u(appUpdaterUI));
            g0VarF.setCanceledOnTouchOutside(false);
        }
    }

    @Override // rs4.n0
    public void i() {
        m2.e("MicroMsg.AppUpdaterUI", "no sdcard.", null);
        AppUpdaterUI appUpdaterUI = this.f349304a;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = appUpdaterUI.f181835f;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        if (appUpdaterUI.isFinishing()) {
            return;
        }
        AppUpdaterUI.G6(appUpdaterUI);
    }
}
