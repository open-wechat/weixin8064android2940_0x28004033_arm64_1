package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f273020d;

    /* renamed from: e, reason: collision with root package name */
    public Object f273021e;

    /* renamed from: f, reason: collision with root package name */
    public Object f273022f;

    /* renamed from: g, reason: collision with root package name */
    public int f273023g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f273024h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ cv3.d f273025i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d4 f273026m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(MMPAGView mMPAGView, cv3.d dVar, d4 d4Var, Continuation continuation) {
        super(2, continuation);
        this.f273024h = mMPAGView;
        this.f273025i = dVar;
        this.f273026m = d4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        t3 t3Var = new t3(this.f273024h, this.f273025i, this.f273026m, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        return t3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        Object objInvokeSuspend = ((t3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273023g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMPAGView mMPAGView = this.f273024h;
            this.f273020d = mMPAGView;
            cv3.d dVar = this.f273025i;
            this.f273021e = dVar;
            d4 d4Var = this.f273026m;
            this.f273022f = d4Var;
            this.f273023g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            mMPAGView.a(new r3(d4Var, dVar, rVar));
            dVar.setOnDismissListener(new s3(mMPAGView, rVar, d4Var));
            dVar.show();
            if (rVar.i() == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4");
        return f0Var;
    }
}
