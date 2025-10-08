package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f375903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f375904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f375905f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f375904e = str;
        this.f375905f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        m1 m1Var = new m1(this.f375904e, this.f375905f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        return m1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        Object objInvokeSuspend = ((m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f375903d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            mt3.t tVar = mt3.t.f306821d;
            String appId = this.f375904e;
            kotlin.jvm.internal.o.f(appId, "$appId");
            this.f375903d = 1;
            if (tVar.g(appId, this.f375905f, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$2");
        return f0Var;
    }
}
