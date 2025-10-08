package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public final class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f174433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f174434e;

    public i3(z2 z2Var, l3 l3Var) {
        this.f174433d = z2Var;
        this.f174434e = l3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l3 l3Var;
        tw4.d5 d5Var;
        tw4.d5 d5Var2;
        int iOrdinal = this.f174433d.ordinal();
        if ((iOrdinal != 0 && iOrdinal != 5 && iOrdinal != 2 && iOrdinal != 3) || (d5Var = (l3Var = this.f174434e).f174482l) == null || d5Var == null) {
            return;
        }
        if (!(d5Var.isShowing()) || (d5Var2 = l3Var.f174482l) == null) {
            return;
        }
        d5Var2.dismiss();
    }
}
