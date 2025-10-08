package wz3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.t {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f418433d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418434e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f418435f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f418436g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f418437h;

    public l(Continuation continuation) {
        super(6, continuation);
    }

    @Override // di5.t
    public Object I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$1");
        l lVar = new l((Continuation) obj6);
        lVar.f418433d = (qu3.z) obj;
        lVar.f418434e = (qu3.a0) obj2;
        lVar.f418435f = (qu3.a0) obj3;
        lVar.f418436g = (FrameLayout.LayoutParams) obj4;
        lVar.f418437h = (e) obj5;
        Object objInvokeSuspend = lVar.invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f fVar = new f((qu3.z) this.f418433d, (qu3.a0) this.f418434e, (qu3.a0) this.f418435f, (FrameLayout.LayoutParams) this.f418436g, (e) this.f418437h);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$1");
        return fVar;
    }
}
