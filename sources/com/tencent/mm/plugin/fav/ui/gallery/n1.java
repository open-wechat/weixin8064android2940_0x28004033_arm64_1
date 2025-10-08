package com.tencent.mm.plugin.fav.ui.gallery;

/* loaded from: classes13.dex */
public class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f95410d;

    /* renamed from: e */
    public final /* synthetic */ o1 f95411e;

    public n1(o1 o1Var, int i16) {
        this.f95411e = o1Var;
        this.f95410d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        o1 o1Var = this.f95411e;
        r1 r1Var = o1Var.f95421i;
        r1Var.f95443d.f95360h = false;
        h1 h1Var = r1Var.f95440a;
        if (h1Var != null) {
            ((i0) h1Var).b(o1Var.f95416d, this.f95410d);
        }
    }
}
