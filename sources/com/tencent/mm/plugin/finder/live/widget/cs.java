package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.to1;

/* loaded from: classes.dex */
public final class cs extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs f111484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ to1 f111485f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(zs zsVar, to1 to1Var, Continuation continuation) {
        super(2, continuation);
        this.f111484e = zsVar;
        this.f111485f = to1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cs(this.f111484e, this.f111485f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((cs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111483d;
        zs zsVar = this.f111484e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int integer = this.f111485f.getInteger(0);
            this.f111483d = 1;
            obj = zs.R(zsVar, integer, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            d0.h(zsVar, false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
