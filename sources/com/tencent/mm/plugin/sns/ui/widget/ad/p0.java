package com.tencent.mm.plugin.sns.ui.widget.ad;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes3.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f161176d;

    /* renamed from: e */
    public final /* synthetic */ q0 f161177e;

    /* renamed from: f */
    public final /* synthetic */ v0 f161178f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f161177e = q0Var;
        this.f161178f = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        p0 p0Var = new p0(this.f161177e, this.f161178f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        return p0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        Object objInvokeSuspend = ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161176d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f161176d = 1;
            if (j1.b(1500L, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = q0.f161180f;
        SnsMethodCalculate.markStartTimeMs("access$getMCanceled$p", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
        boolean z16 = this.f161177e.f161181d;
        SnsMethodCalculate.markEndTimeMs("access$getMCanceled$p", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
        if (!z16) {
            v0.z(this.f161178f);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18$onAnimationEnd$1");
        return f0Var;
    }
}
