package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f285144d;

    /* renamed from: e, reason: collision with root package name */
    public Object f285145e;

    /* renamed from: f, reason: collision with root package name */
    public Object f285146f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f285147g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f285148h;

    /* renamed from: i, reason: collision with root package name */
    public int f285149i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var, Continuation continuation) {
        super(continuation);
        this.f285148h = x0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemAccessibility$onBindViewHolder$1");
        this.f285147g = obj;
        this.f285149i |= Integer.MIN_VALUE;
        Object objH = x0.H(this.f285148h, null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemAccessibility$onBindViewHolder$1");
        return objH;
    }
}
