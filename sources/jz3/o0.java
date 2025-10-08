package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f285071d;

    /* renamed from: e */
    public final /* synthetic */ r0 f285072e;

    /* renamed from: f */
    public int f285073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f285072e = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$1");
        this.f285071d = obj;
        this.f285073f |= Integer.MIN_VALUE;
        Object objE = this.f285072e.E(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$1");
        return objE;
    }
}
