package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f187639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f187641f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u5 f187642g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(String str, boolean z16, u5 u5Var, Continuation continuation) {
        super(2, continuation);
        this.f187640e = str;
        this.f187641f = z16;
        this.f187642g = u5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k5(this.f187640e, this.f187641f, this.f187642g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f187639d;
        String talker = this.f187640e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u70.e1 e1Var = u70.e1.f370457a;
            kotlin.jvm.internal.o.f(talker, "$talker");
            this.f187639d = 1;
            obj = e1Var.b(talker, false, this.f187641f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        i80.t tVar = (i80.t) obj;
        if (tVar != null) {
            kotlin.jvm.internal.o.d(talker);
            u5.i0(this.f187642g, talker, true, tVar);
        }
        return oh5.f0.f319900a;
    }
}
