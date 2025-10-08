package jz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.b96;

/* loaded from: classes4.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ TingCategoryView f284943d;

    /* renamed from: e */
    public final /* synthetic */ b96 f284944e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(TingCategoryView tingCategoryView, b96 b96Var, Continuation continuation) {
        super(2, continuation);
        this.f284943d = tingCategoryView;
        this.f284944e = b96Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        c3 c3Var = new c3(this.f284943d, this.f284944e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        return c3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        c3 c3Var = (c3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c3Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        TingCategoryView tingCategoryView = this.f284943d;
        tingCategoryView.setContainerBackgroundColor(tingCategoryView.getContext().getResources().getColor(R.color.d));
        tingCategoryView.g(this.f284944e);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$2$1");
        return f0Var;
    }
}
