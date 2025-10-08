package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.m2;

/* loaded from: classes4.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418533d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f418535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f418536g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f418537h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418538i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418539m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, h2 h2Var, float f16, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f418535f = v0Var;
        this.f418536g = h2Var;
        this.f418537h = f16;
        this.f418538i = h0Var;
        this.f418539m = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        u0 u0Var = new u0(this.f418535f, this.f418536g, this.f418537h, this.f418538i, this.f418539m, continuation);
        u0Var.f418534e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        return u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        Object objInvokeSuspend = ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        m2 completionFlow;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418533d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f418534e;
            x0 x0VarF = this.f418535f.f();
            if (x0VarF == null || (completionFlow = x0VarF.getCompletionFlow()) == null) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
                return f0Var;
            }
            kotlinx.coroutines.flow.j[] jVarArr = {new q0(new kotlinx.coroutines.flow.w1(completionFlow)), new t0(this.f418536g)};
            int i17 = kotlinx.coroutines.flow.j1.f292947a;
            al5.v vVar = new al5.v(ph5.z.A(jVarArr), th5.m.f364638d, -2, zk5.u.SUSPEND);
            n0 n0Var = new n0(this.f418535f, this.f418537h, this.f418538i, x0Var, this.f418539m, this.f418536g);
            this.f418533d = 1;
            if (vVar.a(n0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1");
        return f0Var;
    }
}
