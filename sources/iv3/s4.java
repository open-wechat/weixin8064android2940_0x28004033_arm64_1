package iv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f273007d;

    /* renamed from: e */
    public final /* synthetic */ long f273008e;

    /* renamed from: f */
    public final /* synthetic */ Context f273009f;

    /* renamed from: g */
    public final /* synthetic */ c6 f273010g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(long j16, Context context, c6 c6Var, Continuation continuation) {
        super(2, continuation);
        this.f273008e = j16;
        this.f273009f = context;
        this.f273010g = c6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        s4 s4Var = new s4(this.f273008e, this.f273009f, this.f273010g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        return s4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        Object objInvokeSuspend = ((s4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.o lifecycle;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273007d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f273007d = 1;
            if (kotlinx.coroutines.j1.b(this.f273008e, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        Object obj2 = this.f273009f;
        androidx.lifecycle.y yVar = obj2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) obj2 : null;
        boolean z16 = ((yVar == null || (lifecycle = yVar.getLifecycle()) == null) ? null : lifecycle.b()) != androidx.lifecycle.n.RESUMED;
        if (!z16) {
            pw3.x0.H0(new long[]{0, 100});
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f273010g.j(), "doFullScreenVibrateDelay isNotResumed is " + z16, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$1");
        return f0Var;
    }
}
