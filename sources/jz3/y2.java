package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y2 extends vh5.d {

    /* renamed from: d */
    public Object f285192d;

    /* renamed from: e */
    public /* synthetic */ Object f285193e;

    /* renamed from: f */
    public final /* synthetic */ a3 f285194f;

    /* renamed from: g */
    public int f285195g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(a3 a3Var, Continuation continuation) {
        super(continuation);
        this.f285194f = a3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$onViewRecycled$1");
        this.f285193e = obj;
        this.f285195g |= Integer.MIN_VALUE;
        Object objH = this.f285194f.h(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$onViewRecycled$1");
        return objH;
    }
}
