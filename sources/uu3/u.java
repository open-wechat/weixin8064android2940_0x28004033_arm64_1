package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f376028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376029e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376030f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f376029e = str;
        this.f376030f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        u uVar = new u(this.f376029e, this.f376030f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        Object objInvokeSuspend = ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376028d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            mt3.t tVar = mt3.t.f306821d;
            this.f376028d = 1;
            if (tVar.g(this.f376029e, this.f376030f, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1$1");
        return f0Var;
    }
}
