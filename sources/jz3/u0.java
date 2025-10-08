package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u0 extends vh5.d {

    /* renamed from: d */
    public Object f285124d;

    /* renamed from: e */
    public /* synthetic */ Object f285125e;

    /* renamed from: f */
    public final /* synthetic */ v0 f285126f;

    /* renamed from: g */
    public int f285127g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f285126f = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$onViewRecycled$1");
        this.f285125e = obj;
        this.f285127g |= Integer.MIN_VALUE;
        Object objS = v0.S(this.f285126f, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$onViewRecycled$1");
        return objS;
    }
}
