package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f191861d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191862e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f191862e = cVar;
        this.f191863f = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n9(this.f191862e, this.f191863f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f191861d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ox.o1 o1Var = (ox.o1) bv4.n0.c(ox.o1.class);
            nx4.c cVar = this.f191862e;
            Activity activityG = cVar.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            String strH1 = cVar.s().h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            this.f191861d = 1;
            if (((nx.l) o1Var).Na(activityG, strH1, this.f191863f, this) == aVar) {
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
