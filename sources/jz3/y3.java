package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f285196d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f285197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z3 f285198f;

    /* renamed from: g, reason: collision with root package name */
    public int f285199g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(z3 z3Var, Continuation continuation) {
        super(continuation);
        this.f285198f = z3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem$onViewRecycled$1");
        this.f285197e = obj;
        this.f285199g |= Integer.MIN_VALUE;
        Object objH = this.f285198f.h(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem$onViewRecycled$1");
        return objH;
    }
}
