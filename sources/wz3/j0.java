package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f418413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f418414e;

    public j0(v0 v0Var, float f16) {
        this.f418413d = v0Var;
        this.f418414e = f16;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        v0 v0Var = this.f418413d;
        if (v0.n(v0Var)) {
            int iM = v0.m(v0Var);
            x0 x0VarF = v0Var.f();
            v0.o(v0Var, iM + (((int) (x0VarF != null ? x0VarF.getCurrentPosInMills() : 0L)) - ((int) this.f418414e)));
        } else {
            int iM2 = v0.m(v0Var);
            x0 x0VarF2 = v0Var.f();
            v0.o(v0Var, iM2 + ((int) (x0VarF2 != null ? x0VarF2.getCurrentPosInMills() : 0L)));
        }
        SnsMethodCalculate.markStartTimeMs("access$setFirstPlayed$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        v0Var.f418545m = false;
        SnsMethodCalculate.markEndTimeMs("access$setFirstPlayed$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        SnsMethodCalculate.markStartTimeMs("access$setHasBreakVideoStarted$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        v0Var.f418547o = false;
        SnsMethodCalculate.markEndTimeMs("access$setHasBreakVideoStarted$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        SnsMethodCalculate.markStartTimeMs("access$setHasPrepared$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        v0Var.f418546n = false;
        SnsMethodCalculate.markEndTimeMs("access$setHasPrepared$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController");
        x0 x0VarF3 = v0Var.f();
        if (x0VarF3 != null) {
            x0VarF3.pause();
        }
        x0 x0VarF4 = v0Var.f();
        if (x0VarF4 != null) {
            x0VarF4.stop();
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        return f0Var;
    }
}
