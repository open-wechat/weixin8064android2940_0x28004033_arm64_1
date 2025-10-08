package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x2 extends vh5.d {

    /* renamed from: d */
    public Object f285181d;

    /* renamed from: e */
    public /* synthetic */ Object f285182e;

    /* renamed from: f */
    public final /* synthetic */ a3 f285183f;

    /* renamed from: g */
    public int f285184g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(a3 a3Var, Continuation continuation) {
        super(continuation);
        this.f285183f = a3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$onBindViewHolder$1");
        this.f285182e = obj;
        this.f285184g |= Integer.MIN_VALUE;
        Object objC = this.f285183f.c(null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$onBindViewHolder$1");
        return objC;
    }
}
