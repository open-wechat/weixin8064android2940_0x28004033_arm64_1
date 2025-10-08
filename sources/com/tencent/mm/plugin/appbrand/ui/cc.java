package com.tencent.mm.plugin.appbrand.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;

/* loaded from: classes6.dex */
public class cc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ec f84402d;

    public cc(ec ecVar) {
        this.f84402d = ecVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f84402d.f84463b;
        boolean z16 = AppBrandXWebDownloadProxyUI.f84259i;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "showNeedDownloadConfirmDialog, finishing[%b] destroyed[%b]", Boolean.valueOf(appBrandXWebDownloadProxyUI.isFinishing()), Boolean.valueOf(appBrandXWebDownloadProxyUI.activityHasDestroyed()));
        if (appBrandXWebDownloadProxyUI.isFinishing() || appBrandXWebDownloadProxyUI.activityHasDestroyed()) {
            return;
        }
        ac acVar = new ac(appBrandXWebDownloadProxyUI);
        if (DebuggerShell.f73159d) {
            acVar.onClick(null, 0);
            return;
        }
        bc bcVar = new bc(appBrandXWebDownloadProxyUI);
        AppCompatActivity context = appBrandXWebDownloadProxyUI.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = appBrandXWebDownloadProxyUI.getContext().getString(R.string.f46316sd);
        aVar.A = false;
        aVar.f198338v = c05.b.a(context).getString(R.string.f46315sc);
        aVar.E = acVar;
        aVar.f198339w = c05.b.a(context).getString(R.string.f46314sb);
        aVar.F = bcVar;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(366L, 1L, 1L, false);
    }
}
