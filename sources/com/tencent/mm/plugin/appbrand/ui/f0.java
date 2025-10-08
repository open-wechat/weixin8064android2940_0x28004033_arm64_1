package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes13.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f84466e;

    public f0(g0 g0Var, boolean z16) {
        this.f84466e = g0Var;
        this.f84465d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f84465d;
        g0 g0Var = this.f84466e;
        if (z16) {
            AppBrandAuthorizeUI.P6(g0Var.f84500b.f84528e, g0Var.f84499a);
        } else {
            h0 h0Var = g0Var.f84500b;
            AppBrandAuthorizeUI.P6(h0Var.f84528e, h0Var.f84527d);
        }
        g0Var.f84500b.f84528e.h7();
        ((com.tencent.mm.ui.base.preference.h0) g0Var.f84500b.f84528e.f84085n).notifyDataSetChanged();
    }
}
