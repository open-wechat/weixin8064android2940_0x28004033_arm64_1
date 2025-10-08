package kz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f294696d;

    /* renamed from: e, reason: collision with root package name */
    public Object f294697e;

    /* renamed from: f, reason: collision with root package name */
    public Object f294698f;

    /* renamed from: g, reason: collision with root package name */
    public int f294699g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f294700h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f1 f294701i;

    /* renamed from: m, reason: collision with root package name */
    public int f294702m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, Continuation continuation) {
        super(continuation);
        this.f294701i = f1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick$onBindViewHolder$1");
        this.f294700h = obj;
        this.f294702m |= Integer.MIN_VALUE;
        Object objK = f1.K(this.f294701i, null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick$onBindViewHolder$1");
        return objK;
    }
}
