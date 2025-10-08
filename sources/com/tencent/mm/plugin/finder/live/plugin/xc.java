package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f108986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f108987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f108988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wc f108989h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(long j16, long j17, String str, wc wcVar, Continuation continuation) {
        super(2, continuation);
        this.f108986e = j16;
        this.f108987f = j17;
        this.f108988g = str;
        this.f108989h = wcVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xc(this.f108986e, this.f108987f, this.f108988g, this.f108989h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108985d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f108988g;
            wc wcVar = this.f108989h;
            int i17 = wcVar.A;
            this.f108985d = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayPluginEx", "pay, giftId:null price:" + i17 + ",comboId:" + str + ",liveId:" + this.f108986e + ",objectId:" + this.f108987f, null);
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context = wcVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d4Var.e(context, wcVar.S0(), null, 1, i17, str, "", 1, null, 7, new ad(nVar, wcVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
