package iv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f272987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f272988f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zx3.p f272989g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f272990h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(SnsInfo snsInfo, d4 d4Var, zx3.p pVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f272987e = snsInfo;
        this.f272988f = d4Var;
        this.f272989g = pVar;
        this.f272990h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        r2 r2Var = new r2(this.f272987e, this.f272988f, this.f272989g, this.f272990h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        return r2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        Object objInvokeSuspend = ((r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272986d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarE = mt3.o.f306761d.e(bv3.d0.c(this.f272987e));
            q2 q2Var = new q2(this.f272988f, this.f272989g, this.f272990h);
            this.f272986d = 1;
            if (((kotlinx.coroutines.flow.g3) jVarE).a(q2Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5");
        return f0Var;
    }
}
