package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PString;

/* loaded from: classes4.dex */
public class w8 implements g7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SightVideoFullScreenView f160901a;

    public w8(SightVideoFullScreenView sightVideoFullScreenView) {
        this.f160901a = sightVideoFullScreenView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs(gl.d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
        try {
            SightVideoFullScreenView.c(this.f160901a, i16 / 1000);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs(gl.d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
        try {
            SightVideoFullScreenView sightVideoFullScreenView = this.f160901a;
            int i17 = SightVideoFullScreenView.f156910x0;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            boolean z16 = sightVideoFullScreenView.f156930x;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "video onStart", null);
                int iG = SightVideoFullScreenView.g(this.f160901a);
                SightVideoFullScreenView sightVideoFullScreenView2 = this.f160901a;
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                int i18 = sightVideoFullScreenView2.F;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                if (iG >= i18 || SightVideoFullScreenView.g(this.f160901a) < 0) {
                    SightVideoFullScreenView.h(this.f160901a).a(0);
                    SightVideoFullScreenView.b(this.f160901a).s(0, SightVideoFullScreenView.i(this.f160901a));
                } else {
                    SightVideoFullScreenView.h(this.f160901a).a(SightVideoFullScreenView.g(this.f160901a) / 1000);
                    SightVideoFullScreenView.b(this.f160901a).s(SightVideoFullScreenView.g(this.f160901a), SightVideoFullScreenView.i(this.f160901a));
                }
                SightVideoFullScreenView sightVideoFullScreenView3 = this.f160901a;
                SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                boolean z17 = sightVideoFullScreenView3.G;
                SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                if (z17) {
                    this.f160901a.l();
                } else {
                    this.f160901a.w();
                }
                SightVideoFullScreenView sightVideoFullScreenView4 = this.f160901a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                sightVideoFullScreenView4.N = jCurrentTimeMillis;
                SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                SightVideoFullScreenView sightVideoFullScreenView5 = this.f160901a;
                SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                sightVideoFullScreenView5.f156930x = false;
                SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public boolean e(PString pString, PString pString2) {
        SightVideoFullScreenView sightVideoFullScreenView = this.f160901a;
        SnsMethodCalculate.markStartTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
        try {
            int i16 = SightVideoFullScreenView.f156910x0;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            String str = sightVideoFullScreenView.f156911J;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            String strN = mx3.t0.n("adId", str);
            if (!com.tencent.mm.vfs.w6.k(strN)) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                String str2 = sightVideoFullScreenView.f156911J;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                mx3.t0.e("adId", str2, false, 62, 0, new v8(this));
                SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "streamPath is exist", null);
            pString.value = strN;
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            sightVideoFullScreenView.f156929w = true;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            boolean z16 = sightVideoFullScreenView.f156930x;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            if (z16) {
                int iG = SightVideoFullScreenView.g(sightVideoFullScreenView);
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                int i17 = sightVideoFullScreenView.F;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                if (iG >= i17 || SightVideoFullScreenView.g(sightVideoFullScreenView) < 0) {
                    SightVideoFullScreenView.h(sightVideoFullScreenView).a(0);
                    SightVideoFullScreenView.b(sightVideoFullScreenView).s(0, SightVideoFullScreenView.i(sightVideoFullScreenView));
                } else {
                    SightVideoFullScreenView.h(sightVideoFullScreenView).a(SightVideoFullScreenView.g(sightVideoFullScreenView) / 1000);
                    SightVideoFullScreenView.b(sightVideoFullScreenView).s(SightVideoFullScreenView.g(sightVideoFullScreenView), SightVideoFullScreenView.i(sightVideoFullScreenView));
                }
            }
            SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
            return true;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
        int i16 = SightVideoFullScreenView.f156910x0;
        SnsMethodCalculate.markStartTimeMs("access$1108", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SightVideoFullScreenView sightVideoFullScreenView = this.f160901a;
        sightVideoFullScreenView.S++;
        SnsMethodCalculate.markEndTimeMs("access$1108", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        sightVideoFullScreenView.getClass();
        SnsMethodCalculate.markStartTimeMs("restart", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            sightVideoFullScreenView.f156916h.k(0, true);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2");
    }
}
