package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m3 extends vh5.d {

    /* renamed from: d */
    public Object f285049d;

    /* renamed from: e */
    public Object f285050e;

    /* renamed from: f */
    public /* synthetic */ Object f285051f;

    /* renamed from: g */
    public final /* synthetic */ o3 f285052g;

    /* renamed from: h */
    public int f285053h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(o3 o3Var, Continuation continuation) {
        super(continuation);
        this.f285052g = o3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$onBindViewHolder$1");
        this.f285051f = obj;
        this.f285053h |= Integer.MIN_VALUE;
        Object objC = this.f285052g.c(null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$onBindViewHolder$1");
        return objC;
    }
}
