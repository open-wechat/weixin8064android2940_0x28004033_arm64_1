package wz3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes4.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418360d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c2 f418362f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.z f418363g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AdClickActionInfo f418364h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418365i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.n1 f418366m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h2 f418367n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(c2 c2Var, com.tencent.mm.plugin.sns.storage.z zVar, AdClickActionInfo adClickActionInfo, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.sns.storage.n1 n1Var, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f418362f = c2Var;
        this.f418363g = zVar;
        this.f418364h = adClickActionInfo;
        this.f418365i = h0Var;
        this.f418366m = n1Var;
        this.f418367n = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        d1 d1Var = new d1(this.f418362f, this.f418363g, this.f418364h, this.f418365i, this.f418366m, this.f418367n, continuation);
        d1Var.f418361e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return d1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        Object objInvokeSuspend = ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418360d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f418361e;
            c2 c2Var = this.f418362f;
            c2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getPlayCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            SnsMethodCalculate.markEndTimeMs("getPlayCommandFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            kotlinx.coroutines.flow.j jVarH = kotlinx.coroutines.flow.l.h(c2Var.f418295f);
            c1 c1Var = new c1(this.f418362f, this.f418363g, this.f418364h, this.f418365i, x0Var, this.f418366m, this.f418367n);
            this.f418360d = 1;
            if (jVarH.a(c1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1");
        return f0Var;
    }
}
