package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n3 extends vh5.d {

    /* renamed from: d */
    public Object f285066d;

    /* renamed from: e */
    public /* synthetic */ Object f285067e;

    /* renamed from: f */
    public final /* synthetic */ o3 f285068f;

    /* renamed from: g */
    public int f285069g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(o3 o3Var, Continuation continuation) {
        super(continuation);
        this.f285068f = o3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$onViewRecycled$1");
        this.f285067e = obj;
        this.f285069g |= Integer.MIN_VALUE;
        Object objH = this.f285068f.h(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$onViewRecycled$1");
        return objH;
    }
}
