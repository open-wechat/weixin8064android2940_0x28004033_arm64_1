package iv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f272795d;

    /* renamed from: e */
    public int f272796e;

    /* renamed from: f */
    public final /* synthetic */ zx3.p f272797f;

    /* renamed from: g */
    public final /* synthetic */ Context f272798g;

    /* renamed from: h */
    public final /* synthetic */ d4 f272799h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(zx3.p pVar, Context context, d4 d4Var, Continuation continuation) {
        super(2, continuation);
        this.f272797f = pVar;
        this.f272798g = context;
        this.f272799h = d4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        f2 f2Var = new f2(this.f272797f, this.f272798g, this.f272799h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        return f2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        Object objInvokeSuspend = ((f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        androidx.lifecycle.o lifecycle;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272796e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zx3.p pVar = this.f272797f;
            pVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getVibrateDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
            int i17 = pVar.f447990j;
            SnsMethodCalculate.markEndTimeMs("getVibrateDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
            long j17 = i17;
            this.f272795d = j17;
            this.f272796e = 1;
            if (kotlinx.coroutines.j1.b(j17, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
                return aVar;
            }
            j16 = j17;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
                throw illegalStateException;
            }
            j16 = this.f272795d;
            ResultKt.throwOnFailure(obj);
        }
        Object obj2 = this.f272798g;
        androidx.lifecycle.y yVar = obj2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) obj2 : null;
        boolean z16 = ((yVar == null || (lifecycle = yVar.getLifecycle()) == null) ? null : lifecycle.b()) != androidx.lifecycle.n.RESUMED;
        if (!z16) {
            pw3.x0.H0(new long[]{0, 100});
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f272799h.j(), "vibrateJob delay " + j16 + ' ' + z16, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$1");
        return f0Var;
    }
}
