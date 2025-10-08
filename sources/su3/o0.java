package su3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes4.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f359122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f359123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f359124f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(s0 s0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f359123e = s0Var;
        this.f359124f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        o0 o0Var = new o0(this.f359123e, this.f359124f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        return o0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        Object objInvokeSuspend = ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f359122d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s0 s0Var = this.f359123e;
            int iIntValue = ((Number) ((g3) s0.f(s0Var)).getValue()).intValue();
            int i17 = this.f359124f;
            if (iIntValue == 1) {
                s0.a(s0Var, i17);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
                return f0Var;
            }
            i2 i2VarF = s0.f(s0Var);
            n0 n0Var = new n0(s0Var, i17);
            this.f359122d = 1;
            if (((g3) i2VarF).a(n0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.d dVar = new oh5.d();
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$notifyBindCurrentProductViewData$1");
        throw dVar;
    }
}
