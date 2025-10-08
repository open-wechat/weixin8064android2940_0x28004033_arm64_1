package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f418523d;

    /* renamed from: e */
    public int f418524e;

    /* renamed from: f */
    public final /* synthetic */ s1 f418525f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var, Continuation continuation) {
        super(continuation);
        this.f418525f = s1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$2$2$1");
        this.f418523d = obj;
        this.f418524e |= Integer.MIN_VALUE;
        Object objEmit = this.f418525f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$2$2$1");
        return objEmit;
    }
}
