package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.y0;

/* loaded from: classes3.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368411d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f368412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f368413f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t64.k f368414g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(di5.l lVar, t64.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f368413f = lVar;
        this.f368414g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        x xVar = new x(this.f368413f, this.f368414g, continuation);
        xVar.f368412e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        Object objInvokeSuspend = ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f368411d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f368412e;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
                throw illegalStateException;
            }
            x0Var = (kotlinx.coroutines.x0) this.f368412e;
            ResultKt.throwOnFailure(obj);
        }
        while (y0.h(x0Var)) {
            this.f368413f.invoke(new Float(this.f368414g.f361788j));
            this.f368412e = x0Var;
            this.f368411d = 1;
            if (j1.b(500L, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
                return aVar;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$2");
        return f0Var;
    }
}
