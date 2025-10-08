package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b1 extends vh5.d {

    /* renamed from: d */
    public Object f418304d;

    /* renamed from: e */
    public Object f418305e;

    /* renamed from: f */
    public long f418306f;

    /* renamed from: g */
    public /* synthetic */ Object f418307g;

    /* renamed from: h */
    public final /* synthetic */ c1 f418308h;

    /* renamed from: i */
    public int f418309i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, Continuation continuation) {
        super(continuation);
        this.f418308h = c1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1$1$emit$1");
        this.f418307g = obj;
        this.f418309i |= Integer.MIN_VALUE;
        Object objA = this.f418308h.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1$1$emit$1");
        return objA;
    }
}
