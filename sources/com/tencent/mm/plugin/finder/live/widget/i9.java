package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112065d;

    /* renamed from: e */
    public final /* synthetic */ p9 f112066e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(p9 p9Var, Continuation continuation) {
        super(2, continuation);
        this.f112066e = p9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i9(this.f112066e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112065d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f112065d = 1;
            if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f112066e.f112794d.setVisibility(4);
        return oh5.f0.f319900a;
    }
}
