package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f82005d;

    public t2(u2 u2Var) {
        this.f82005d = u2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 u2Var = this.f82005d;
        g3 g3Var = u2Var.G;
        if (g3Var == null) {
            return;
        }
        g3Var.y(u2Var, "scene_swipe_back");
    }
}
