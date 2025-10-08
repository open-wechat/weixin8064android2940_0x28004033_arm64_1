package com.tencent.mm.plugin.websearch;

/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mh4.l1 f171585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f171586e;

    public q(mh4.l1 l1Var, s sVar) {
        this.f171585d = l1Var;
        this.f171586e = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mh4.l1 l1Var = this.f171585d;
        rg0.j1.d().g(new mh4.r1(l1Var));
        s sVar = this.f171586e;
        String imageSearchSessionId = l1Var.E;
        kotlin.jvm.internal.o.f(imageSearchSessionId, "imageSearchSessionId");
        sVar.c(6, imageSearchSessionId, l1Var.f305199f, 0, this.f171586e.a(l1Var.C));
    }
}
