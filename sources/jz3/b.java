package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f284919d;

    /* renamed from: e */
    public /* synthetic */ Object f284920e;

    /* renamed from: f */
    public final /* synthetic */ c f284921f;

    /* renamed from: g */
    public int f284922g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f284921f = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem$onViewRecycled$1");
        this.f284920e = obj;
        this.f284922g |= Integer.MIN_VALUE;
        Object objH = this.f284921f.h(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem$onViewRecycled$1");
        return objH;
    }
}
