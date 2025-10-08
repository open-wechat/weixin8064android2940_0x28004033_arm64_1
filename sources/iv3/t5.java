package iv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f273028d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f273029e;

    /* renamed from: f */
    public final /* synthetic */ c6 f273030f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(SnsInfo snsInfo, c6 c6Var, Continuation continuation) {
        super(2, continuation);
        this.f273029e = snsInfo;
        this.f273030f = c6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        t5 t5Var = new t5(this.f273029e, this.f273030f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        return t5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        Object objInvokeSuspend = ((t5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273028d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarE = q4.f272976d.e(bv3.d0.c(this.f273029e));
            r4 r4Var = c6.Q;
            SnsMethodCalculate.markStartTimeMs("access$getMIsPlayingState$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            c6 c6Var = this.f273030f;
            kotlinx.coroutines.flow.i2 i2Var = c6Var.f272741J;
            SnsMethodCalculate.markEndTimeMs("access$getMIsPlayingState$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            r5 r5Var = new r5(null);
            s5 s5Var = new s5(c6Var);
            this.f273028d = 1;
            Object objA = al5.b0.a(s5Var, new kotlinx.coroutines.flow.j[]{jVarE, i2Var}, kotlinx.coroutines.flow.g2.f292921d, new kotlinx.coroutines.flow.f2(r5Var, null), this);
            if (objA != uh5.a.f373049d) {
                objA = f0Var;
            }
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1");
        return f0Var;
    }
}
