package pq3;

import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.ui.LoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ SnsStarListUIC f329955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(SnsStarListUIC snsStarListUIC, Continuation continuation) {
        super(2, continuation);
        this.f329955d = snsStarListUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        h4 h4Var = new h4(this.f329955d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        return h4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        Object objInvokeSuspend = ((h4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$setLoadFinish$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsStarListUIC snsStarListUIC = this.f329955d;
        snsStarListUIC.f152800r = true;
        SnsMethodCalculate.markEndTimeMs("access$setLoadFinish$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markStartTimeMs("access$getLoadingDownView$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markEndTimeMs("access$getLoadingDownView$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        LoadingMoreView loadingMoreView = snsStarListUIC.f152790e;
        if (loadingMoreView != null) {
            loadingMoreView.b(0, "");
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListUIC$showEndFooterView$2");
        return f0Var;
    }
}
