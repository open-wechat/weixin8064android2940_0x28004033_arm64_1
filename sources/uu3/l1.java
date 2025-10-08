package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f375886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f375887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f375888f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m2 f375889g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f375890h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(String str, d3 d3Var, m2 m2Var, String str2, Continuation continuation) {
        super(2, continuation);
        this.f375887e = str;
        this.f375888f = d3Var;
        this.f375889g = m2Var;
        this.f375890h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        l1 l1Var = new l1(this.f375887e, this.f375888f, this.f375889g, this.f375890h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        return l1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        Object objInvokeSuspend = ((l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f375886d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            mt3.t tVar = mt3.t.f306821d;
            String str = this.f375887e;
            kotlinx.coroutines.flow.j jVarE = tVar.e(str);
            k1 k1Var = new k1(this.f375888f, this.f375889g, str, this.f375890h);
            this.f375886d = 1;
            if (((kotlinx.coroutines.flow.g3) jVarE).a(k1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2");
        return f0Var;
    }
}
