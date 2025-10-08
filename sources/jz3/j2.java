package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j2 extends vh5.d {

    /* renamed from: d */
    public Object f285022d;

    /* renamed from: e */
    public /* synthetic */ Object f285023e;

    /* renamed from: f */
    public final /* synthetic */ k2 f285024f;

    /* renamed from: g */
    public int f285025g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(k2 k2Var, Continuation continuation) {
        super(continuation);
        this.f285024f = k2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemReport$onBindViewHolder$1");
        this.f285023e = obj;
        this.f285025g |= Integer.MIN_VALUE;
        Object objI = k2.I(this.f285024f, null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemReport$onBindViewHolder$1");
        return objI;
    }
}
