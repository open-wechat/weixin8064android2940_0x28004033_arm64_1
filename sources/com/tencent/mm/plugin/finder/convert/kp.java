package com.tencent.mm.plugin.finder.convert;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.km2;

/* loaded from: classes2.dex */
public final class kp extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f98207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp f98208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98209f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98210g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(sf2.r1 r1Var, pp ppVar, int i16, c75.s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f98207d = r1Var;
        this.f98208e = ppVar;
        this.f98209f = i16;
        this.f98210g = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kp(this.f98207d, this.f98208e, this.f98209f, this.f98210g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        kp kpVar = (kp) create((km2) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kpVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new jp(this.f98207d, this.f98208e, this.f98209f, this.f98210g));
        return oh5.f0.f319900a;
    }
}
