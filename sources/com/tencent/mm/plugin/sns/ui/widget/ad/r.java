package com.tencent.mm.plugin.sns.ui.widget.ad;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f161183d;

    /* renamed from: e */
    public final /* synthetic */ s f161184e;

    /* renamed from: f */
    public final /* synthetic */ v0 f161185f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f161184e = sVar;
        this.f161185f = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        r rVar = new r(this.f161184e, this.f161185f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        Object objInvokeSuspend = ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161183d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f161183d = 1;
            if (j1.b(2000L, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = s.f161188f;
        SnsMethodCalculate.markStartTimeMs("access$getMCanceled$p", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9");
        boolean z16 = this.f161184e.f161189d;
        SnsMethodCalculate.markEndTimeMs("access$getMCanceled$p", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9");
        if (!z16) {
            v0.x(this.f161185f);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processSingleImageViews$9$onAnimationEnd$1");
        return f0Var;
    }
}
