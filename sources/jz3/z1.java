package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z1 extends vh5.d {

    /* renamed from: d */
    public Object f285202d;

    /* renamed from: e */
    public /* synthetic */ Object f285203e;

    /* renamed from: f */
    public final /* synthetic */ c2 f285204f;

    /* renamed from: g */
    public int f285205g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f285204f = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$1");
        this.f285203e = obj;
        this.f285205g |= Integer.MIN_VALUE;
        Object objC = this.f285204f.C(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$1");
        return objC;
    }
}
