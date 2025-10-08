package uu3;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f376038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f376040f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(Context context, SnsInfo snsInfo, d3 d3Var, Continuation continuation) {
        super(2, continuation);
        this.f376038d = context;
        this.f376039e = snsInfo;
        this.f376040f = d3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        u3 u3Var = new u3(this.f376038d, this.f376039e, this.f376040f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        return u3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        u3 u3Var = (u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u3Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Preloader", "add tagListView~", null);
        Context context = this.f376038d;
        SnsCardAdTagListView snsCardAdTagListView = new SnsCardAdTagListView(context);
        snsCardAdTagListView.setTagSpace(is4.a.b(context, 8));
        snsCardAdTagListView.setContext(context);
        snsCardAdTagListView.a(this.f376039e.getAdXml().adCardTagInfo.f156295a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout frameLayoutR = this.f376040f.r();
        if (frameLayoutR != null) {
            frameLayoutR.addView(snsCardAdTagListView, layoutParams);
        }
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Preloader", "add tagListView~ end", null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2$1");
        return f0Var;
    }
}
