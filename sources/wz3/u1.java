package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f418540d;

    /* renamed from: e */
    public int f418541e;

    /* renamed from: f */
    public final /* synthetic */ v1 f418542f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, Continuation continuation) {
        super(continuation);
        this.f418542f = v1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$3$2$1");
        this.f418540d = obj;
        this.f418541e |= Integer.MIN_VALUE;
        Object objEmit = this.f418542f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$3$2$1");
        return objEmit;
    }
}
