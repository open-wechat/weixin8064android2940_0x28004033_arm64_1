package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f284908d;

    /* renamed from: e */
    public int f284909e;

    /* renamed from: f */
    public final /* synthetic */ c2 f284910f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c2 c2Var, Continuation continuation) {
        super(2, continuation);
        this.f284910f = c2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        a2 a2Var = new a2(this.f284910f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        return a2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        Object objInvokeSuspend = ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f284909e;
        c2 c2Var = this.f284910f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsJankActivity.f159934t.a(c2Var.name(), "loadCustomItemInfo");
            this.f284908d = jCurrentTimeMillis;
            this.f284909e = 1;
            if (c2Var.E(this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
                throw illegalStateException;
            }
            j16 = this.f284908d;
            ResultKt.throwOnFailure(obj);
        }
        SnsJankActivity.f159934t.b(c2Var.name());
        c2Var.x("MicroMsg.Improve.TimelineItemLoad", "itemLoad cost:" + (System.currentTimeMillis() - j16));
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad$itemLoad$2");
        return f0Var;
    }
}
