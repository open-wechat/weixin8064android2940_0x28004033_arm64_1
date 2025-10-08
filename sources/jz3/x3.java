package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x3 extends vh5.d {

    /* renamed from: d */
    public Object f285185d;

    /* renamed from: e */
    public Object f285186e;

    /* renamed from: f */
    public /* synthetic */ Object f285187f;

    /* renamed from: g */
    public final /* synthetic */ z3 f285188g;

    /* renamed from: h */
    public int f285189h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(z3 z3Var, Continuation continuation) {
        super(continuation);
        this.f285188g = z3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem$onBindViewHolder$1");
        this.f285187f = obj;
        this.f285189h |= Integer.MIN_VALUE;
        Object objC = this.f285188g.c(null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem$onBindViewHolder$1");
        return objC;
    }
}
