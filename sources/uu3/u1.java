package uu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f376032d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f376033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376034f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376035g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3 f376036h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(String str, SnsInfo snsInfo, d3 d3Var, Continuation continuation) {
        super(2, continuation);
        this.f376034f = str;
        this.f376035g = snsInfo;
        this.f376036h = d3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        u1 u1Var = new u1(this.f376034f, this.f376035g, this.f376036h, continuation);
        u1Var.f376033e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        return u1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        Object objInvokeSuspend = ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376032d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f376033e;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            SnsInfo snsInfo = this.f376035g;
            String str = this.f376034f;
            kotlinx.coroutines.l.d(x0Var, o0Var, null, new s1(snsInfo, str, null), 2, null);
            kotlinx.coroutines.flow.j jVarE = mt3.i.f306687d.e(str);
            t1 t1Var = new t1(this.f376036h);
            this.f376032d = 1;
            if (((kotlinx.coroutines.flow.g3) jVarE).a(t1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$3");
        return f0Var;
    }
}
