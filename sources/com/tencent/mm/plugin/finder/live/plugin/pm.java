package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class pm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f107871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm(kn knVar) {
        super(0);
        this.f107871d = knVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        kn knVar = this.f107871d;
        ld2.e1 e1Var = (ld2.e1) knVar.f107199q;
        synchronized (e1Var.f297596b) {
            z16 = !e1Var.f297595a.isEmpty();
        }
        if (z16) {
            ah0.v.V(new om(knVar));
            knVar.H1();
        }
        return oh5.f0.f319900a;
    }
}
