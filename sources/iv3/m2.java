package iv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272883d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f272884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f272885f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AdAttitudeAttractView f272886g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f272887h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f272888i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ zx3.p f272889m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(d4 d4Var, AdAttitudeAttractView adAttitudeAttractView, SnsInfo snsInfo, Context context, zx3.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f272885f = d4Var;
        this.f272886g = adAttitudeAttractView;
        this.f272887h = snsInfo;
        this.f272888i = context;
        this.f272889m = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        m2 m2Var = new m2(this.f272885f, this.f272886g, this.f272887h, this.f272888i, this.f272889m, continuation);
        m2Var.f272884e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        return m2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        Object objInvokeSuspend = ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272883d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f272884e;
            d4 d4Var = this.f272885f;
            AdSocialAttitudeView adSocialAttitudeViewI = d4Var.I();
            nr3.f0 f0Var2 = adSocialAttitudeViewI != null && adSocialAttitudeViewI.m() ? nr3.f0.f313616e : nr3.f0.f313615d;
            kotlinx.coroutines.l.d(x0Var, null, null, new j2(this.f272887h, this.f272885f, this.f272888i, this.f272889m, new kotlin.jvm.internal.h0(), null), 3, null);
            kotlinx.coroutines.flow.i2 cheerPagIsPlayedFlow = this.f272886g.getCheerPagIsPlayedFlow();
            kotlin.jvm.internal.o.f(cheerPagIsPlayedFlow, "getCheerPagIsPlayedFlow(...)");
            nr3.z2 z2Var = nr3.z2.f313937a;
            String snsId = this.f272887h.getSnsId();
            SnsMethodCalculate.markStartTimeMs("getLikeFlowWithDefault", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            kotlinx.coroutines.flow.j[] jVarArr = {new nr3.u2(z2Var.a(snsId)), new nr3.x2(z2Var.b(snsId))};
            int i17 = kotlinx.coroutines.flow.j1.f292947a;
            kotlinx.coroutines.flow.j0 j0Var = new kotlinx.coroutines.flow.j0(new nr3.y2(f0Var2, null), new al5.v(ph5.z.A(jVarArr), th5.m.f364638d, -2, zk5.u.SUSPEND));
            SnsMethodCalculate.markEndTimeMs("getLikeFlowWithDefault", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            k2 k2Var = new k2(null);
            l2 l2Var = new l2(d4Var);
            this.f272883d = 1;
            Object objA = al5.b0.a(l2Var, new kotlinx.coroutines.flow.j[]{cheerPagIsPlayedFlow, j0Var}, kotlinx.coroutines.flow.g2.f292921d, new kotlinx.coroutines.flow.f2(k2Var, null), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6");
        return f0Var;
    }
}
