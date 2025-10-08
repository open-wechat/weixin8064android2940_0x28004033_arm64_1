package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f115115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f115116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f115116e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f115116e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f115115d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f115115d = 1;
            if (l.a(this.f115116e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
