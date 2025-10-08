package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f418489d;

    /* renamed from: e, reason: collision with root package name */
    public int f418490e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f418491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f418491f = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$1$2$1");
        this.f418489d = obj;
        this.f418490e |= Integer.MIN_VALUE;
        Object objEmit = this.f418491f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$1$2$1");
        return objEmit;
    }
}
