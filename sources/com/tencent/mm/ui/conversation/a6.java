package com.tencent.mm.ui.conversation;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class a6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f194534d;

    public a6(b6 b6Var) {
        this.f194534d = b6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b6 b6Var = this.f194534d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = b6Var.f194581e.f195126d;
        if (g0Var != null && g0Var.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "update dialog is showing.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "show update dialog", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 27L, 1L, false);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49160k43));
        r1Var.m(R.string.k3l);
        r1Var.a(true);
        r1Var.b(new y5(this));
        r1Var.e(new z5(this));
        r1Var.o();
        b6Var.f194581e.f195126d = r1Var.f198589c;
        qp4.n1.a();
    }
}
