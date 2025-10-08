package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f418555d;

    /* renamed from: e */
    public int f418556e;

    /* renamed from: f */
    public final /* synthetic */ y1 f418557f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var, Continuation continuation) {
        super(continuation);
        this.f418557f = y1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$4$2$1");
        this.f418555d = obj;
        this.f418556e |= Integer.MIN_VALUE;
        Object objEmit = this.f418557f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$4$2$1");
        return objEmit;
    }
}
