package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f65749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f65750f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f65749e = c1Var;
        this.f65750f = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f65749e, this.f65750f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65748d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.p pVar = this.f65749e.f65774g;
            this.f65748d = 1;
            if (pVar.invoke(this.f65750f, this) == aVar) {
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
