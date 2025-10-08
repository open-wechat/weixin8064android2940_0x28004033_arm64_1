package wz3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import nr3.z2;

/* loaded from: classes4.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418281d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f418283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f418284g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.n1 f418285h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418286i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.j1 f418287m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418288n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t2 f418289o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(h2 h2Var, c2 c2Var, com.tencent.mm.plugin.sns.storage.n1 n1Var, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.sns.storage.j1 j1Var, kotlin.jvm.internal.h0 h0Var2, t2 t2Var, Continuation continuation) {
        super(2, continuation);
        this.f418283f = h2Var;
        this.f418284g = c2Var;
        this.f418285h = n1Var;
        this.f418286i = h0Var;
        this.f418287m = j1Var;
        this.f418288n = h0Var2;
        this.f418289o = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        a2 a2Var = new a2(this.f418283f, this.f418284g, this.f418285h, this.f418286i, this.f418287m, this.f418288n, this.f418289o, continuation);
        a2Var.f418282e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        return a2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        Object objInvokeSuspend = ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418281d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f418282e;
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            kotlinx.coroutines.flow.j[] jVarArr = new kotlinx.coroutines.flow.j[4];
            jVarArr[0] = new q1(this.f418283f);
            z2 z2Var = z2.f313937a;
            c2 c2Var = this.f418284g;
            SnsInfo snsInfoI = c2Var.i();
            String snsId = snsInfoI != null ? snsInfoI.getSnsId() : null;
            if (snsId == null) {
                snsId = "";
            }
            jVarArr[1] = new t1(z2Var.b(snsId));
            SnsInfo snsInfoI2 = c2Var.i();
            String snsId2 = snsInfoI2 != null ? snsInfoI2.getSnsId() : null;
            if (snsId2 == null) {
                snsId2 = "";
            }
            jVarArr[2] = new w1(z2Var.a(snsId2));
            SnsInfo snsInfoI3 = c2Var.i();
            String snsId3 = snsInfoI3 != null ? snsInfoI3.getSnsId() : null;
            String str = snsId3 != null ? snsId3 : "";
            SnsMethodCalculate.markStartTimeMs("getAdCommentFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            nr3.k0 k0Var = new nr3.k0(z2.f313938b, str);
            SnsMethodCalculate.markEndTimeMs("getAdCommentFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            jVarArr[3] = new z1(k0Var);
            int i17 = kotlinx.coroutines.flow.j1.f292947a;
            al5.v vVar = new al5.v(ph5.z.A(jVarArr), th5.m.f364638d, -2, zk5.u.SUSPEND);
            n1 n1Var = new n1(this.f418284g, this.f418285h, this.f418286i, h0Var, this.f418287m, x0Var, this.f418283f, this.f418288n, this.f418289o);
            this.f418281d = 1;
            if (vVar.a(n1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1");
        return f0Var;
    }
}
