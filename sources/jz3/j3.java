package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j3 extends vh5.d {

    /* renamed from: d */
    public Object f285026d;

    /* renamed from: e */
    public /* synthetic */ Object f285027e;

    /* renamed from: f */
    public final /* synthetic */ o3 f285028f;

    /* renamed from: g */
    public int f285029g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(o3 o3Var, Continuation continuation) {
        super(continuation);
        this.f285028f = o3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$loadCustomInMainThread$1");
        this.f285027e = obj;
        this.f285029g |= Integer.MIN_VALUE;
        Object objD = this.f285028f.D(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$loadCustomInMainThread$1");
        return objD;
    }
}
