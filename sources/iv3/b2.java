package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f272715d;

    /* renamed from: e */
    public Object f272716e;

    /* renamed from: f */
    public int f272717f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272718g;

    /* renamed from: h */
    public final /* synthetic */ d4 f272719h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(kotlin.jvm.internal.h0 h0Var, d4 d4Var, Continuation continuation) {
        super(2, continuation);
        this.f272718g = h0Var;
        this.f272719h = d4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        b2 b2Var = new b2(this.f272718g, this.f272719h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        return b2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        Object objInvokeSuspend = ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MMPAGView cheerPAGView;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272717f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.h0 h0Var = this.f272718g;
            this.f272715d = h0Var;
            d4 d4Var = this.f272719h;
            this.f272716e = d4Var;
            this.f272717f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            h0Var.f292782d = new a2(d4Var, h0Var, rVar);
            AdSocialAttitudeView adSocialAttitudeViewI = d4Var.I();
            if (adSocialAttitudeViewI != null && (cheerPAGView = adSocialAttitudeViewI.getCheerPAGView()) != null) {
                cheerPAGView.b((s65.u1) h0Var.f292782d);
            }
            if (rVar.i() == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1");
        return f0Var;
    }
}
