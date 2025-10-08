package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t0 extends vh5.d {

    /* renamed from: d */
    public Object f285111d;

    /* renamed from: e */
    public /* synthetic */ Object f285112e;

    /* renamed from: f */
    public final /* synthetic */ v0 f285113f;

    /* renamed from: g */
    public int f285114g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f285113f = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$onBindViewHolder$1");
        this.f285112e = obj;
        this.f285114g |= Integer.MIN_VALUE;
        Object objR = v0.R(this.f285113f, null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$onBindViewHolder$1");
        return objR;
    }
}
