package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f376088d;

    /* renamed from: e */
    public final /* synthetic */ z2 f376089e;

    /* renamed from: f */
    public int f376090f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f376089e = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEventHelper$collect$1");
        this.f376088d = obj;
        this.f376090f |= Integer.MIN_VALUE;
        this.f376089e.a(null, this);
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicTemplateEventHelper$collect$1");
        return aVar;
    }
}
