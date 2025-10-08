package su3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes4.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f359111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f359112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f359113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(s0 s0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f359112e = s0Var;
        this.f359113f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        k0 k0Var = new k0(this.f359112e, this.f359113f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        Object objInvokeSuspend = ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f359111d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s0 s0Var = this.f359112e;
            int iIntValue = ((Number) ((g3) s0.f(s0Var)).getValue()).intValue();
            int i17 = this.f359113f;
            if (iIntValue == 1) {
                s0.b(s0Var, i17);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
                return f0Var;
            }
            i2 i2VarF = s0.f(s0Var);
            j0 j0Var = new j0(s0Var, i17);
            this.f359111d = 1;
            if (((g3) i2VarF).a(j0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.d dVar = new oh5.d();
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doStatusTwoAnimNoPAG$1");
        throw dVar;
    }
}
