package com.tencent.mm.plugin.magicbrush;

/* loaded from: classes8.dex */
public final class u4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x4 f139407d;

    public u4(x4 x4Var) {
        this.f139407d = x4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j23.e0 e0Var = (j23.e0) this.f139407d.f139437b.get();
        if (e0Var != null) {
            ((p23.r0) e0Var).r();
        }
    }
}
