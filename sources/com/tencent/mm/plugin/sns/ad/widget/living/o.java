package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f153957d;

    /* renamed from: e */
    public final /* synthetic */ AdLivingStreamContainer f153958e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AdLivingStreamContainer adLivingStreamContainer, Continuation continuation) {
        super(2, continuation);
        this.f153958e = adLivingStreamContainer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        o oVar = new o(this.f153958e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        Object objInvokeSuspend = ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strA;
        uq3.e0 e0VarB;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f153957d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            AdLivingStreamContainer adLivingStreamContainer = this.f153958e;
            uq3.f0 f0VarB = AdLivingStreamContainer.b(adLivingStreamContainer);
            if (f0VarB == null || (e0VarB = f0VarB.b()) == null || (strA = e0VarB.a()) == null) {
                strA = "";
            }
            this.f153957d = 1;
            obj = AdLivingStreamContainer.e(adLivingStreamContainer, strA, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$wallPaperBitmapDefer$1");
        return obj;
    }
}
