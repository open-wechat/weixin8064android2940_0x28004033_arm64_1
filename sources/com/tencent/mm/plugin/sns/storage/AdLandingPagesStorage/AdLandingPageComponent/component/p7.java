package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.mm.pointers.PString;

/* loaded from: classes4.dex */
public class p7 implements com.tencent.mm.plugin.sns.ui.g7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x7 f155675a;

    public p7(x7 x7Var) {
        this.f155675a = x7Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs(gl.d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ys3.a aVar = this.f155675a.f315112u;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        aVar.a();
        com.tencent.mm.sdk.platformtools.x3.h(new o7(this, i16 / 1000));
        SnsMethodCalculate.markEndTimeMs(gl.d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
        SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7 x7Var = this.f155675a;
        x7Var.C = true;
        SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.f156098z = i16;
        SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ImageView imageView = x7Var.L;
        boolean z16 = false;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        try {
            if (x7.Z(x7Var).getVideoTotalTime() != i16) {
                VideoPlayerSeekBar videoPlayerSeekBarZ = x7.Z(x7Var);
                SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                int i17 = x7Var.f156098z;
                SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                videoPlayerSeekBarZ.setVideoTotalTime(i17);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "onStart", null);
            nx3.n0 n0VarS = x7Var.s();
            n0VarS.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdSightVideoSeekTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            long j16 = n0VarS.f315189r;
            SnsMethodCalculate.markEndTimeMs("getAdSightVideoSeekTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            int i18 = (int) j16;
            if (x7.a0(x7Var) instanceof SnsAdNativeLandingPagesUI) {
                ((SnsAdNativeLandingPagesUI) x7.a0(x7Var)).i8();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "snsId = " + x7Var.s().k() + ", adSightVideoSeekTime = " + i18 + ", isFirstSightVideoComp = " + x7Var.B1, null);
                if (x7Var.B1) {
                    int i19 = i16 * 1000;
                    SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                    SnsMethodCalculate.markStartTimeMs("checkAdPos", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                    if (i18 > 0 && i18 < i19) {
                        z16 = true;
                    }
                    SnsMethodCalculate.markEndTimeMs("checkAdPos", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                    SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                    if (z16) {
                        x7.c0(x7Var).s(i18, true);
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public boolean e(PString pString, PString pString2) {
        SnsMethodCalculate.markStartTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
        long jCurrentTimeMillis = System.currentTimeMillis();
        x7 x7Var = this.f155675a;
        String str = x7.g0(x7Var).F;
        String strN = mx3.t0.n("adId", str);
        if (!com.tencent.mm.vfs.w6.k(strN)) {
            try {
                int i16 = x7Var.f155307e.E;
                x7Var.s().l();
                SnsMethodCalculate.markStartTimeMs("reportSightCacheHit", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper");
                ((rd5.t0) rd5.t0.f344539d).g(new ss3.b(false));
                SnsMethodCalculate.markEndTimeMs("reportSightCacheHit", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper");
            } catch (Throwable unused) {
            }
            if (x7.g0(x7Var).S) {
                mx3.t0.e("adId", str, false, 62, 0, new l7(this, str, strN, jCurrentTimeMillis));
            } else {
                mx3.t0.f("adId", str, new m7(this, str, jCurrentTimeMillis));
            }
            SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
            return false;
        }
        try {
            int i17 = x7Var.f155307e.E;
            x7Var.s().l();
            SnsMethodCalculate.markStartTimeMs("reportSightCacheHit", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper");
            ((rd5.t0) rd5.t0.f344539d).g(new ss3.b(true));
            SnsMethodCalculate.markEndTimeMs("reportSightCacheHit", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$CacheHitStaticHelper");
        } catch (Throwable unused2) {
        }
        pString.value = strN;
        SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.W = true;
        SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
        com.tencent.mm.sdk.platformtools.x3.h(new n7(this));
        SnsMethodCalculate.markStartTimeMs("access$1108", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7 x7Var = this.f155675a;
        x7Var.G++;
        SnsMethodCalculate.markEndTimeMs("access$1108", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ys3.a aVar = x7Var.f315112u;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("recordVideoCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
        aVar.f439219a = true;
        SnsMethodCalculate.markEndTimeMs("recordVideoCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.f156092x.k(0, true);
        SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6");
    }
}
