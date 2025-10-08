package qu3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class s0 implements j11.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f340376a;

    public s0(uq3.i0 adGamePlayableClickActionInfo, long j16) {
        kotlin.jvm.internal.o.g(adGamePlayableClickActionInfo, "adGamePlayableClickActionInfo");
        this.f340376a = j16;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$AdPreRenderColdStartResultCallback");
        try {
            long j16 = this.f340376a;
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            m2.e("AdWeappPreRenderHelper", "prerender WeApp fail, errCode is " + i16 + ", errMsg is " + str + ", preRenderTimeCost is " + jElapsedRealtime, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 18);
            pw3.d0.a("ad_weapp_pre_render", "preRender failed, check error and costTime", i16, (int) jElapsedRealtime, str);
        } catch (Throwable th6) {
            pw3.p.c("AdWeappPreRenderHelper", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$AdPreRenderColdStartResultCallback");
    }

    @Override // j11.v0
    public void onSuccess() {
        SnsMethodCalculate.markStartTimeMs("onSuccess", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$AdPreRenderColdStartResultCallback");
        try {
            long j16 = this.f340376a;
            boolean z16 = x8.f182599a;
            m2.j("AdWeappPreRenderHelper", "prerender WeApp success! preRenderTimeCost is " + (SystemClock.elapsedRealtime() - j16), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 17);
        } catch (Throwable th6) {
            pw3.p.c("AdWeappPreRenderHelper", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onSuccess", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$AdPreRenderColdStartResultCallback");
    }
}
