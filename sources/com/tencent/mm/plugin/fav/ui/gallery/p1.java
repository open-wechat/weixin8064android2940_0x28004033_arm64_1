package com.tencent.mm.plugin.fav.ui.gallery;

/* loaded from: classes13.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f95424d;

    /* renamed from: e */
    public final /* synthetic */ q1 f95425e;

    public p1(q1 q1Var, int i16) {
        this.f95425e = q1Var;
        this.f95424d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        q1 q1Var = this.f95425e;
        r1 r1Var = q1Var.f95431f;
        r1Var.f95443d.f95360h = false;
        h1 h1Var = r1Var.f95440a;
        if (h1Var != null) {
            ((i0) h1Var).b(q1Var.f95429d, this.f95424d);
        }
    }
}
