package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m2 extends vh5.d {

    /* renamed from: d */
    public Object f285045d;

    /* renamed from: e */
    public /* synthetic */ Object f285046e;

    /* renamed from: f */
    public final /* synthetic */ q2 f285047f;

    /* renamed from: g */
    public int f285048g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(q2 q2Var, Continuation continuation) {
        super(continuation);
        this.f285047f = q2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem$loadCustomInMainThread$1");
        this.f285046e = obj;
        this.f285048g |= Integer.MIN_VALUE;
        Object objD = this.f285047f.D(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem$loadCustomInMainThread$1");
        return objD;
    }
}
