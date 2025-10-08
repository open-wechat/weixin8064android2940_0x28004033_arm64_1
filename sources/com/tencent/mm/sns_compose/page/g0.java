package com.tencent.mm.sns_compose.page;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lu4.g f182984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f182985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(lu4.g gVar, d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f182984d = gVar;
        this.f182985e = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f182984d, this.f182985e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        d74.d dVar;
        d74.d dVar2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) this.f182985e.getValue()).booleanValue();
        lu4.g gVar = this.f182984d;
        gVar.f300778n = zBooleanValue;
        d74.d dVar3 = gVar.f300777m;
        if (dVar3 != null) {
            if (zBooleanValue) {
                if (!dVar3.isPlaying() && (dVar2 = gVar.f300777m) != null) {
                    dVar2.start();
                }
            } else if (dVar3.isPlaying() && (dVar = gVar.f300777m) != null) {
                dVar.pause();
            }
        }
        return oh5.f0.f319900a;
    }
}
