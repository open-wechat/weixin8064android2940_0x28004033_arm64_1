package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ms0;
import wq4.st1;

/* loaded from: classes.dex */
public final class ka extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112304d;

    /* renamed from: e */
    public final /* synthetic */ qa f112305e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(qa qaVar, Continuation continuation) {
        super(2, continuation);
        this.f112305e = qaVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ka(this.f112305e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ka) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112304d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.f112304d = 1;
        qa qaVar = this.f112305e;
        qaVar.getClass();
        th5.n nVar = new th5.n(uh5.f.b(this));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargeIncreaseDurationWidget", "modifyChargeFreeTimeDuration " + qd2.a.f335566a.s(qaVar.a()), null);
        st1 st1Var = new st1();
        st1Var.set(0, qaVar.a());
        tb2.e eVar = qaVar.f112902b;
        long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 12);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(st1Var.toByteArray()));
        rb2.f1 f1Var = new rb2.f1(j16, j17, 1, ms0Var);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f1Var.q(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f9y), 500L);
        ma5.g gVarJ = f1Var.j();
        gVarJ.K(new ga(nVar, qaVar));
        Context context2 = qaVar.f112901a;
        MMActivity mMActivity = context2 instanceof MMActivity ? (MMActivity) context2 : null;
        if (mMActivity != null) {
            gVarJ.m(mMActivity);
        }
        Object objA = nVar.a();
        return objA == aVar ? aVar : objA;
    }
}
