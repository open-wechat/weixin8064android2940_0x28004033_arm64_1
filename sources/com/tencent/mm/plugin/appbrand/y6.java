package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class y6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f86904d;

    public y6(k6 k6Var) {
        this.f86904d = k6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.widget.q qVar;
        k6 k6Var = this.f86904d;
        if (this == k6Var.P2.d() && (qVar = k6Var.f70478r) != null && qVar.getHeight() > 0 && k6Var.d0() != null) {
            k6Var.c("MoveOffScreenFunc getPageContainer().setTranslationY(%d)", Integer.valueOf(k6Var.f70478r.getHeight()));
            k6Var.d0().setTranslationY(k6Var.f70478r.getHeight());
        }
    }
}
