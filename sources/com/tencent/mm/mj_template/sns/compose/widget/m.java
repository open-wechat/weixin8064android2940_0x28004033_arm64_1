package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65983d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f65984e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f65985f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f65985f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f65985f, continuation);
        mVar.f65984e = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65983d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f65984e;
            l lVar = new l(this.f65985f);
            this.f65983d = 1;
            if (x0.d4.d(a0Var, null, null, null, lVar, this, 7, null) == aVar) {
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
