package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f159067d;

    /* renamed from: e, reason: collision with root package name */
    public int f159068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159069f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jz3.s0 f159070g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f159071h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pz3.a f159072i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f159073m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f159074n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ImproveMainUIC improveMainUIC, jz3.s0 s0Var, c75.s0 s0Var2, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f159069f = improveMainUIC;
        this.f159070g = s0Var;
        this.f159071h = s0Var2;
        this.f159072i = aVar;
        this.f159073m = i16;
        this.f159074n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        o0 o0Var = new o0(this.f159069f, this.f159070g, this.f159071h, this.f159072i, this.f159073m, this.f159074n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        return o0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        Object objInvokeSuspend = ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f159068e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SnsMethodCalculate.markStartTimeMs("access$pageInvalid", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            boolean zP3 = this.f159069f.P3();
            SnsMethodCalculate.markEndTimeMs("access$pageInvalid", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            if (zP3) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
                return f0Var;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            jz3.s0 s0Var = this.f159070g;
            c75.s0 s0Var2 = this.f159071h;
            pz3.a aVar2 = this.f159072i;
            int i17 = this.f159073m;
            boolean z16 = this.f159074n;
            this.f159067d = jCurrentTimeMillis;
            this.f159068e = 1;
            if (s0Var.c(s0Var2, aVar2, i17, z16, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
                throw illegalStateException;
            }
            j16 = this.f159067d;
            ResultKt.throwOnFailure(obj);
        }
        int iHashCode = this.f159071h.itemView.hashCode();
        oz3.s sVar = oz3.s.f323521a;
        sVar.e(iHashCode, this.f159070g.name());
        sVar.d(iHashCode, this.f159072i.k().isAd());
        sVar.b(iHashCode, System.currentTimeMillis() - j16);
        sVar.c(iHashCode);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1$getItemConvert$1$onBindViewHolder$1");
        return f0Var;
    }
}
