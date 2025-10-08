package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b2 extends vh5.d {

    /* renamed from: d */
    public Object f284926d;

    /* renamed from: e */
    public boolean f284927e;

    /* renamed from: f */
    public /* synthetic */ Object f284928f;

    /* renamed from: g */
    public final /* synthetic */ c2 f284929g;

    /* renamed from: h */
    public int f284930h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f284929g = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$onBindViewHolder$1");
        this.f284928f = obj;
        this.f284930h |= Integer.MIN_VALUE;
        Object objF = c2.F(this.f284929g, null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$onBindViewHolder$1");
        return objF;
    }
}
