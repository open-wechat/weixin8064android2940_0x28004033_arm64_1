package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f418486d;

    /* renamed from: e, reason: collision with root package name */
    public int f418487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f418488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var, Continuation continuation) {
        super(continuation);
        this.f418488f = p0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$1$2$1");
        this.f418486d = obj;
        this.f418487e |= Integer.MIN_VALUE;
        Object objEmit = this.f418488f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1$invokeSuspend$$inlined$map$1$2$1");
        return objEmit;
    }
}
