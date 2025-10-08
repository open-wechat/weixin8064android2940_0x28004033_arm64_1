package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f285099d;

    /* renamed from: e */
    public Object f285100e;

    /* renamed from: f */
    public Object f285101f;

    /* renamed from: g */
    public /* synthetic */ Object f285102g;

    /* renamed from: h */
    public final /* synthetic */ a0 f285103h;

    /* renamed from: i */
    public int f285104i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f285103h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$1");
        this.f285102g = obj;
        this.f285104i |= Integer.MIN_VALUE;
        Object objE = this.f285103h.E(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$loadCustomItemInfo$1");
        return objE;
    }
}
