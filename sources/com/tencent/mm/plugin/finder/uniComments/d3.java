package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes2.dex */
public final class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f122447d;

    public d3(q3 q3Var) {
        this.f122447d = q3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q3 q3Var = this.f122447d;
        pj0.t tVar = q3Var.f122608x;
        if (tVar != null) {
            tVar.b(new pj0.r(new z2(q3Var), null, 2, null));
        }
    }
}
