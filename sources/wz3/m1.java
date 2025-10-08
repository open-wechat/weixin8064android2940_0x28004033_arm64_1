package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m1 extends vh5.d {

    /* renamed from: d */
    public Object f418448d;

    /* renamed from: e */
    public Object f418449e;

    /* renamed from: f */
    public int f418450f;

    /* renamed from: g */
    public long f418451g;

    /* renamed from: h */
    public /* synthetic */ Object f418452h;

    /* renamed from: i */
    public final /* synthetic */ n1 f418453i;

    /* renamed from: m */
    public int f418454m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, Continuation continuation) {
        super(continuation);
        this.f418453i = n1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$emit$1");
        this.f418452h = obj;
        this.f418454m |= Integer.MIN_VALUE;
        Object objA = this.f418453i.a(0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$emit$1");
        return objA;
    }
}
