package com.tencent.mm.plugin.magicbrush;

/* loaded from: classes8.dex */
public final class v4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x4 f139420d;

    public v4(x4 x4Var) {
        this.f139420d = x4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j23.e0 e0Var = (j23.e0) this.f139420d.f139437b.get();
        if (e0Var != null) {
            ((p23.r0) e0Var).v();
        }
    }
}
