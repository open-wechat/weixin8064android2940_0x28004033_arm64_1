package wz3;

import com.tencent.mm.plugin.sns.storage.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f418310d;

    /* renamed from: e */
    public int f418311e;

    /* renamed from: f */
    public int f418312f;

    /* renamed from: g */
    public float f418313g;

    /* renamed from: h */
    public int f418314h;

    /* renamed from: i */
    public final /* synthetic */ c2 f418315i;

    /* renamed from: m */
    public final /* synthetic */ t2 f418316m;

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.m1 f418317n;

    /* renamed from: o */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418318o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, t2 t2Var, com.tencent.mm.plugin.sns.storage.m1 m1Var, kotlin.jvm.internal.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f418315i = c2Var;
        this.f418316m = t2Var;
        this.f418317n = m1Var;
        this.f418318o = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$startWordingPlayAnim$1");
        b2 b2Var = new b2(this.f418315i, this.f418316m, this.f418317n, this.f418318o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$startWordingPlayAnim$1");
        return b2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$startWordingPlayAnim$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$startWordingPlayAnim$1");
        Object objInvokeSuspend = ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$startWordingPlayAnim$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$startWordingPlayAnim$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0109  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x012d -> B:113:0x0133). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wz3.b2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
