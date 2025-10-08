package iv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273108d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f273109e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f273110f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d4 f273111g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f273112h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(SnsInfo snsInfo, d4 d4Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f273110f = snsInfo;
        this.f273111g = d4Var;
        this.f273112h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        y1 y1Var = new y1(this.f273110f, this.f273111g, this.f273112h, continuation);
        y1Var.f273109e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        return y1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        Object objInvokeSuspend = ((y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273108d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f273109e;
            kotlinx.coroutines.flow.j jVarE = e4.f272785d.e(bv3.d0.c(this.f273110f));
            x1 x1Var = new x1(this.f273111g, x0Var, this.f273112h);
            this.f273108d = 1;
            if (((kotlinx.coroutines.flow.g3) jVarE).a(x1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4");
        return f0Var;
    }
}
