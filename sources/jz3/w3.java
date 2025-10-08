package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w3 extends vh5.d {

    /* renamed from: d */
    public Object f285172d;

    /* renamed from: e */
    public /* synthetic */ Object f285173e;

    /* renamed from: f */
    public final /* synthetic */ z3 f285174f;

    /* renamed from: g */
    public int f285175g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(z3 z3Var, Continuation continuation) {
        super(continuation);
        this.f285174f = z3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem$loadCustomInMainThread$1");
        this.f285173e = obj;
        this.f285175g |= Integer.MIN_VALUE;
        Object objD = this.f285174f.D(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem$loadCustomInMainThread$1");
        return objD;
    }
}
