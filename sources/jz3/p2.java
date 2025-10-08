package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class p2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f285081d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f285082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f285083f;

    /* renamed from: g, reason: collision with root package name */
    public int f285084g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q2 q2Var, Continuation continuation) {
        super(continuation);
        this.f285083f = q2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem$onViewRecycled$1");
        this.f285082e = obj;
        this.f285084g |= Integer.MIN_VALUE;
        Object objH = this.f285083f.h(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem$onViewRecycled$1");
        return objH;
    }
}
