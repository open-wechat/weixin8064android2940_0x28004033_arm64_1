package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class xo implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.convert.dk f128324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f128325e;

    public xo(com.tencent.mm.plugin.finder.convert.dk dkVar, FinderImmersiveImageUIC finderImmersiveImageUIC) {
        this.f128324d = dkVar;
        this.f128325e = finderImmersiveImageUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f128325e.f125573p;
        if (s0Var != null) {
            this.f128324d.j0(s0Var);
        } else {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
    }
}
