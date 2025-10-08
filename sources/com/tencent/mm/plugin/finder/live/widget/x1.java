package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bp1;
import wq4.yo1;

/* loaded from: classes3.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bp1 f113585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f113586e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(bp1 bp1Var, f2 f2Var, Continuation continuation) {
        super(2, continuation);
        this.f113585d = bp1Var;
        this.f113586e = f2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f113585d, this.f113586e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 x1Var = (x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yo1 yo1Var = (yo1) this.f113585d.getCustom(1);
        if (yo1Var != null) {
            this.f113586e.b(yo1Var);
        }
        return oh5.f0.f319900a;
    }
}
