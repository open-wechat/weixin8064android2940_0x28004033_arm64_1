package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e4 extends vh5.d {

    /* renamed from: d */
    public Object f284956d;

    /* renamed from: e */
    public Object f284957e;

    /* renamed from: f */
    public /* synthetic */ Object f284958f;

    /* renamed from: g */
    public final /* synthetic */ i4 f284959g;

    /* renamed from: h */
    public int f284960h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(i4 i4Var, Continuation continuation) {
        super(continuation);
        this.f284959g = i4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$onBindViewHolder$1");
        this.f284958f = obj;
        this.f284960h |= Integer.MIN_VALUE;
        Object objC = this.f284959g.c(null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$onBindViewHolder$1");
        return objC;
    }
}
