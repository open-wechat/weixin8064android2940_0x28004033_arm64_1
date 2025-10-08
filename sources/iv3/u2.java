package iv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f273038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.p f273039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f273040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f273041g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(zx3.p pVar, d4 d4Var, SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f273039e = pVar;
        this.f273040f = d4Var;
        this.f273041g = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        u2 u2Var = new u2(this.f273039e, this.f273040f, this.f273041g, continuation);
        u2Var.f273038d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        return u2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        u2 u2Var = (u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u2Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f273038d;
        kotlinx.coroutines.l.d(x0Var, null, null, new s2(this.f273039e, this.f273040f, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new t2(this.f273041g, null), 2, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6");
        return f0Var;
    }
}
