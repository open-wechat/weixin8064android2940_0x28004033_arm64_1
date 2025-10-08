package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b4 extends vh5.d {

    /* renamed from: d */
    public Object f284935d;

    /* renamed from: e */
    public /* synthetic */ Object f284936e;

    /* renamed from: f */
    public final /* synthetic */ i4 f284937f;

    /* renamed from: g */
    public int f284938g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(i4 i4Var, Continuation continuation) {
        super(continuation);
        this.f284937f = i4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$loadCustomInMainThread$1");
        this.f284936e = obj;
        this.f284938g |= Integer.MIN_VALUE;
        Object objD = this.f284937f.D(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$loadCustomInMainThread$1");
        return objD;
    }
}
