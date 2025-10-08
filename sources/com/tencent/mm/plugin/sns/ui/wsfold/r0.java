package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f161563d;

    /* renamed from: e, reason: collision with root package name */
    public int f161564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f161565f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jz3.s0 f161566g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f161567h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pz3.a f161568i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f161569m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f161570n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(e1 e1Var, jz3.s0 s0Var, c75.s0 s0Var2, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f161565f = e1Var;
        this.f161566g = s0Var;
        this.f161567h = s0Var2;
        this.f161568i = aVar;
        this.f161569m = i16;
        this.f161570n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        r0 r0Var = new r0(this.f161565f, this.f161566g, this.f161567h, this.f161568i, this.f161569m, this.f161570n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        return r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        Object objInvokeSuspend = ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161564e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (e1.D3(this.f161565f)) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
                return f0Var;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            jz3.s0 s0Var = this.f161566g;
            c75.s0 s0Var2 = this.f161567h;
            pz3.a aVar2 = this.f161568i;
            int i17 = this.f161569m;
            boolean z16 = this.f161570n;
            this.f161563d = jCurrentTimeMillis;
            this.f161564e = 1;
            if (s0Var.c(s0Var2, aVar2, i17, z16, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
                throw illegalStateException;
            }
            j16 = this.f161563d;
            ResultKt.throwOnFailure(obj);
        }
        int iHashCode = this.f161567h.itemView.hashCode();
        oz3.s sVar = oz3.s.f323521a;
        sVar.e(iHashCode, this.f161566g.name());
        sVar.d(iHashCode, this.f161568i.k().isAd());
        sVar.b(iHashCode, System.currentTimeMillis() - j16);
        sVar.c(iHashCode);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        return f0Var;
    }
}
