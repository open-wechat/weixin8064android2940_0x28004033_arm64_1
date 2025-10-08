package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f128180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ac f128181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f128182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(ac acVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f128181e = acVar;
        this.f128182f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wb(this.f128181e, this.f128182f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((wb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128180d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zk5.y0 y0Var = this.f128181e.f125739a;
            oh5.l lVar = new oh5.l(Boolean.FALSE, this.f128182f);
            this.f128180d = 1;
            if (((zk5.o) y0Var).p(lVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
