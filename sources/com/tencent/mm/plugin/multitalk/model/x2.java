package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f141398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(b3 b3Var) {
        super(0);
        this.f141398d = b3Var;
    }

    @Override // di5.a
    public Object invoke() {
        b3 b3Var = this.f141398d;
        rm0.c cVar = b3Var.f141095i;
        if (cVar != null) {
            lm0.c cVar2 = b3Var.f141087a;
            cVar.H = cVar2 != null ? cVar2.f298746e : 0;
            cVar.w(b3Var.f141093g, b3Var.f141094h);
            cVar.u(b3Var.f141093g, b3Var.f141094h);
            cVar.f346952v = true;
            cVar.o();
            um0.h hVar = b3Var.f141091e;
            if (hVar != null) {
                um0.i.f374260a.v(hVar.f374256a, hVar.f374257b);
            }
        }
        return oh5.f0.f319900a;
    }
}
