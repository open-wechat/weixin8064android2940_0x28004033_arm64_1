package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes2.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122387d;

    public a0(o0 o0Var) {
        this.f122387d = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.f122387d;
        pj0.t tVar = o0Var.A;
        if (tVar != null) {
            tVar.b(new pj0.r(new w(o0Var), null, 2, null));
        }
    }
}
