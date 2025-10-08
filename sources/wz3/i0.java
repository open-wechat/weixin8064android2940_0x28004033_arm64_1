package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes4.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f418408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f418410g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2 f418411h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(v0 v0Var, kotlin.jvm.internal.e0 e0Var, float f16, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f418408e = v0Var;
        this.f418409f = e0Var;
        this.f418410g = f16;
        this.f418411h = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        i0 i0Var = new i0(this.f418408e, this.f418409f, this.f418410g, this.f418411h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        Object objInvokeSuspend = ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418407d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0 v0Var = this.f418408e;
            h0 h0Var = new h0(v0Var);
            float f16 = this.f418409f.f292774d;
            long j16 = (long) f16;
            int iMin = Math.min((int) (f16 - this.f418410g), 2000);
            this.f418407d = 1;
            if (b.c(v0Var, h0Var, j16, 50L, iMin, 0, 0, this, 48, null) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        Boolean bool = Boolean.TRUE;
        this.f418407d = 2;
        if (this.f418411h.emit(bool, this) == aVar) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
            return aVar;
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        return f0Var2;
    }
}
