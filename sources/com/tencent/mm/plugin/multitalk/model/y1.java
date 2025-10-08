package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f141403d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(a2 a2Var) {
        super(1);
        this.f141403d = a2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x73.k kVarA;
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y73.h hVar = this.f141403d.f141074a;
        if (hVar != null && (kVarA = hVar.a()) != null) {
            kVarA.a(new z73.o(it));
        }
        return oh5.f0.f319900a;
    }
}
