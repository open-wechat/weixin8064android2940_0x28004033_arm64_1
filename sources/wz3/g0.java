package wz3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418389d;

    /* renamed from: e */
    public /* synthetic */ Object f418390e;

    /* renamed from: f */
    public final /* synthetic */ v0 f418391f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.z f418392g;

    /* renamed from: h */
    public final /* synthetic */ AdClickActionInfo f418393h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418394i;

    /* renamed from: m */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.j1 f418395m;

    /* renamed from: n */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418396n;

    /* renamed from: o */
    public final /* synthetic */ float f418397o;

    /* renamed from: p */
    public final /* synthetic */ float f418398p;

    /* renamed from: q */
    public final /* synthetic */ h2 f418399q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(v0 v0Var, com.tencent.mm.plugin.sns.storage.z zVar, AdClickActionInfo adClickActionInfo, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.sns.storage.j1 j1Var, kotlin.jvm.internal.e0 e0Var, float f16, float f17, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f418391f = v0Var;
        this.f418392g = zVar;
        this.f418393h = adClickActionInfo;
        this.f418394i = h0Var;
        this.f418395m = j1Var;
        this.f418396n = e0Var;
        this.f418397o = f16;
        this.f418398p = f17;
        this.f418399q = h2Var;
    }

    public static final q2 a(kotlinx.coroutines.x0 x0Var, v0 v0Var, float f16) {
        SnsMethodCalculate.markStartTimeMs("access$invokeSuspend$firstPlayBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        SnsMethodCalculate.markStartTimeMs("invokeSuspend$firstPlayBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        q2 q2VarD = kotlinx.coroutines.l.d(x0Var, null, null, new f0(v0Var, f16, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend$firstPlayBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        SnsMethodCalculate.markEndTimeMs("access$invokeSuspend$firstPlayBreakVideo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return q2VarD;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        g0 g0Var = new g0(this.f418391f, this.f418392g, this.f418393h, this.f418394i, this.f418395m, this.f418396n, this.f418397o, this.f418398p, this.f418399q, continuation);
        g0Var.f418390e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return g0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        Object objInvokeSuspend = ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str = "invokeSuspend";
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418389d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f418390e;
            v0 v0Var = this.f418391f;
            v0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getPlayCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            SnsMethodCalculate.markEndTimeMs("getPlayCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            kotlinx.coroutines.flow.j jVarH = kotlinx.coroutines.flow.l.h(v0Var.f418295f);
            d0 d0Var = new d0(this.f418391f, this.f418392g, this.f418393h, this.f418394i, x0Var, this.f418395m, this.f418396n, this.f418397o, this.f418398p, this.f418399q);
            this.f418389d = 1;
            if (jVarH.a(d0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
                return aVar;
            }
            str = "invokeSuspend";
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return f0Var;
    }
}
