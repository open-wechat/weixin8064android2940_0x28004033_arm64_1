package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final js3.i B;
    public com.tencent.mm.ui.widget.dialog.r3 C;

    public i0(Context context, js3.i iVar, ViewGroup viewGroup) {
        super(context, iVar, viewGroup);
        this.B = iVar;
        SnsMethodCalculate.markStartTimeMs("appendClickExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        try {
            vx3.h hVar = this.f155650t;
            if (hVar != null && iVar != null) {
                hVar.b("finderUsername", iVar.f283962s1);
                this.f155650t.b("finderLiveNoticeId", iVar.f283963t1);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("appendClickExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        try {
            g0();
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
    }

    public final int e0() {
        js3.i iVar;
        long j16;
        SnsMethodCalculate.markStartTimeMs("acquireLivingNoticeStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        nx3.n0 n0VarS = s();
        int iF = CdnLogic.kAppTypeFestivalImage;
        if (n0VarS == null || (iVar = this.B) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.FinderLivingNoticeComp", "the page data or info is null, it can't do anything!!!!!", null);
            SnsMethodCalculate.markEndTimeMs("acquireLivingNoticeStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
            return CdnLogic.kAppTypeFestivalImage;
        }
        String strK = n0VarS.k();
        SnsMethodCalculate.markStartTimeMs("stringToLong", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        if (strK != null) {
            try {
                j16 = Long.parseLong(strK);
                SnsMethodCalculate.markEndTimeMs("stringToLong", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
            } catch (Throwable unused) {
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("stringToLong", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
            j16 = 0;
        }
        String strT0 = pw3.x0.t0(j16);
        Bundle bundle = new Bundle();
        bundle.putString("sns_id", strT0);
        String str = iVar.f283962s1;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        bundle.putString("finderUsername", str);
        String str2 = iVar.f283963t1;
        bundle.putString("finderLiveNoticeId", str2 != null ? str2 : "");
        st3.a aVar = new st3.a();
        aVar.d(new e0());
        aVar.c(new f0(this, true));
        ut3.a aVarA = aVar.a();
        if (aVarA != null) {
            iF = com.tencent.mm.sdk.platformtools.c2.f(((vt3.b) aVarA).c(bundle), "status", CdnLogic.kAppTypeFestivalImage);
        }
        SnsMethodCalculate.markEndTimeMs("acquireLivingNoticeStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        return iF;
    }

    public void f0(int i16) {
        SnsMethodCalculate.markStartTimeMs("onLivingStatusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        Button buttonU = U();
        SnsMethodCalculate.markStartTimeMs("getBtnLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f156136u;
        SnsMethodCalculate.markEndTimeMs("getBtnLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        if (buttonU == null || roundedCornerFrameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("onLivingStatusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
            return;
        }
        if (i16 == 513) {
            buttonU.setText(this.f155306d.getText(R.string.j7_));
            buttonU.setEnabled(false);
            buttonU.setAlpha(0.6f);
            roundedCornerFrameLayout.setAlpha(0.6f);
        } else {
            js3.i iVar = this.B;
            if (iVar != null) {
                buttonU.setText(iVar.F);
            }
            buttonU.setEnabled(true);
            buttonU.setAlpha(1.0f);
            roundedCornerFrameLayout.setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onLivingStatusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g0() {
        /*
            r11 = this;
            java.lang.String r0 = "subscribe"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            nx3.n0 r2 = r11.s()
            r3 = 0
            if (r2 == 0) goto Lc4
            js3.i r4 = r11.B
            if (r4 != 0) goto L15
            goto Lc4
        L15:
            st3.a r5 = new st3.a
            r5.<init>()
            com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h0 r6 = new com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h0
            r6.<init>()
            r5.d(r6)
            com.tencent.mm.plugin.sns.ad.landingpage.component.comp.f0 r6 = new com.tencent.mm.plugin.sns.ad.landingpage.component.comp.f0
            r7 = 0
            r6.<init>(r11, r7)
            r5.c(r6)
            ut3.a r5 = r5.a()
            if (r5 == 0) goto Lc0
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r7 = r2.k()
            java.lang.String r8 = "stringToLong"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r1)
            if (r7 == 0) goto L4a
            long r9 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Throwable -> L4a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r1)
            goto L4f
        L4a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r1)
            r9 = 0
        L4f:
            java.lang.String r7 = pw3.x0.t0(r9)
            java.lang.String r8 = r2.n()
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 == 0) goto L61
            java.lang.String r8 = r2.o()
        L61:
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r9 = ""
            if (r7 != 0) goto L68
            r7 = r9
        L68:
            java.lang.String r10 = "sns_id"
            r6.putString(r10, r7)
            if (r8 != 0) goto L71
            r8 = r9
        L71:
            java.lang.String r7 = "uxInfo"
            r6.putString(r7, r8)
            java.lang.String r2 = r2.a()
            if (r2 != 0) goto L7e
            r2 = r9
        L7e:
            java.lang.String r7 = "adExtInfo"
            r6.putString(r7, r2)
            java.lang.String r2 = r4.f283962s1
            if (r2 != 0) goto L88
            r2 = r9
        L88:
            java.lang.String r7 = "finderUsername"
            r6.putString(r7, r2)
            java.lang.String r2 = r4.f283963t1
            if (r2 != 0) goto L92
            goto L93
        L92:
            r9 = r2
        L93:
            java.lang.String r2 = "finderLiveNoticeId"
            r6.putString(r2, r9)
            vt3.b r5 = (vt3.b) r5
            r5.c(r6)
            java.lang.String r2 = "showProgressDialog"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            com.tencent.mm.ui.widget.dialog.r3 r4 = r11.C
            if (r4 != 0) goto Lb2
            r4 = 2131770698(0x7f103d4a, float:1.9172706E38)
            android.content.Context r5 = r11.f155306d
            com.tencent.mm.ui.widget.dialog.r3 r4 = ps3.a.h(r5, r4, r3)
            r11.C = r4
        Lb2:
            if (r4 == 0) goto Lbd
            boolean r3 = r4.isShowing()
            if (r3 != 0) goto Lbd
            r4.show()
        Lbd:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        Lc0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        Lc4:
            java.lang.String r2 = "SnsAd.FinderLivingNoticeComp"
            java.lang.String r4 = "the page data is null, it can't do anything!!!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r4, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i0.g0():void");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
        try {
            super.j();
            f0(e0());
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
    }
}
