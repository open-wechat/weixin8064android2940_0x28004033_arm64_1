package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l0 extends th5.a implements kotlinx.coroutines.q0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272865d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(kotlinx.coroutines.p0 p0Var, q1 q1Var) {
        super(p0Var);
        this.f272865d = q1Var;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$special$$inlined$CoroutineExceptionHandler$1");
        com.tencent.mm.sdk.platformtools.m2.e(this.f272865d.j(), "error = ".concat(oh5.a.b(th6)), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        pw3.p.c("AdContinuousLikeComponent error", th6);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$special$$inlined$CoroutineExceptionHandler$1");
    }
}
