package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m0 extends vh5.d {

    /* renamed from: d */
    public Object f418444d;

    /* renamed from: e */
    public /* synthetic */ Object f418445e;

    /* renamed from: f */
    public final /* synthetic */ n0 f418446f;

    /* renamed from: g */
    public int f418447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f418446f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1$3$emit$1");
        this.f418445e = obj;
        this.f418447g |= Integer.MIN_VALUE;
        Object objA = this.f418446f.a(0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$seekJob$1$3$emit$1");
        return objA;
    }
}
