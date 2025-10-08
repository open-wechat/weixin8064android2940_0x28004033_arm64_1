package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101177d;

    public j4(b7 b7Var) {
        this.f101177d = b7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b7 b7Var = this.f101177d;
        pj0.t tVar = b7Var.F;
        if (tVar != null) {
            tVar.b(new pj0.r(new z3(b7Var), null, 2, null));
        }
    }
}
