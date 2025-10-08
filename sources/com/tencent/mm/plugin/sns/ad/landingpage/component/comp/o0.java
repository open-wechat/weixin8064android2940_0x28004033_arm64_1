package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class o0 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final js3.j B;
    public com.tencent.mm.ui.widget.dialog.r3 C;
    public int D;
    public int E;
    public int F;

    public o0(Context context, js3.j jVar, ViewGroup viewGroup) {
        super(context, jVar, viewGroup);
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.B = jVar;
    }

    public static void e0(o0 o0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("fillAppointmentStatusResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "fillAppointmentStatusResult, errCode is " + i16, null);
        SnsMethodCalculate.markStartTimeMs("showSubscribingResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        fr3.h.b(o0Var.f155306d, i16);
        SnsMethodCalculate.markEndTimeMs("showSubscribingResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        if (o0Var.U() == null || o0Var.B == null) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "fillAppointmentStatusResult, button or mAdLandingFinderLivingNoticeBtnMutiInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("fillAppointmentStatusResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        } else {
            if (i16 == 0) {
                o0Var.F = 513;
                o0Var.g0(513);
            } else if (i16 == -200045 || i16 == -200023) {
                o0Var.E = 2;
                o0Var.h0();
            }
            SnsMethodCalculate.markEndTimeMs("fillAppointmentStatusResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        }
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        SnsMethodCalculate.markStartTimeMs("getViewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        boolean z16 = this.f155312m;
        SnsMethodCalculate.markEndTimeMs("getViewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "viewWillAppear, curComp is " + V().f315124d, null);
            SnsMethodCalculate.markStartTimeMs("doViewWillAppearReqLogic", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            if (this.E == 2) {
                h0();
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "viewAppeared, mLivingStatus is FINDER_LIVE_STARTED", null);
            } else {
                js3.j jVar = this.B;
                int i16 = jVar.f283966u1;
                SnsMethodCalculate.markStartTimeMs("isExpire", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                int syncServerTimeSecond = AdLandingPagesProxy.getInstance().getSyncServerTimeSecond();
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "isExpire, currentTime is " + syncServerTimeSecond + ", finderLiveStartTime is " + i16, null);
                boolean z17 = i16 > 0 && syncServerTimeSecond > i16;
                SnsMethodCalculate.markEndTimeMs("isExpire", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                if (z17) {
                    this.E = 2;
                    h0();
                } else {
                    this.E = 1;
                    SnsMethodCalculate.markStartTimeMs("acquireLivingNoticeStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                    this.D = 1;
                    nx3.n0 n0VarS = s();
                    if (n0VarS != null) {
                        String strT0 = pw3.x0.t0(j0(n0VarS.k()));
                        Bundle bundle = new Bundle();
                        bundle.putString("sns_id", strT0);
                        String str = jVar.f283967v1;
                        boolean z18 = x8.f182599a;
                        if (str == null) {
                            str = "";
                        }
                        bundle.putString("finderUsername", str);
                        String str2 = jVar.f283968w1;
                        bundle.putString("finderLiveNoticeId", str2 != null ? str2 : "");
                        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "acquireLivingNoticeStatus, snsId is " + strT0 + ", finderUsername is " + jVar.f283967v1 + ", finderLiveNoticeId is " + jVar.f283968w1, null);
                        st3.a aVar = new st3.a();
                        aVar.d(new k0());
                        aVar.c(new l0(this, true));
                        ut3.a aVarA = aVar.a();
                        if (aVarA != null) {
                            ((vt3.b) aVarA).c(bundle);
                        }
                        SnsMethodCalculate.markEndTimeMs("acquireLivingNoticeStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "the page data or info is null, it can't do anything!!!!!", null);
                        SnsMethodCalculate.markEndTimeMs("acquireLivingNoticeStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("doViewWillAppearReqLogic", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        }
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        if (this.E == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "doBtnClick, mLivingStatus is FINDER_LIVE_STARTED, jumpToFinderProfileUI", null);
            i0();
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        } else {
            if (this.D != 2) {
                com.tencent.mm.sdk.platformtools.m2.s("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "doBtnClick, mRequestStatus not finish, the mRequestStatus is " + this.D, null);
                SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                return;
            }
            if (this.F == 513) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "doBtnClick, mAppointmentStatus is FINDER_LIVING_NOTICE_SUBSCRIBED, jumpToFinderProfileUI", null);
                i0();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "doBtnClick, mAppointmentStatus is FINDER_LIVING_NOTICE_NO_SUBSCRIBED, subscribe", null);
                k0();
            }
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        }
    }

    public void f0(int i16) {
        js3.j jVar;
        SnsMethodCalculate.markStartTimeMs("appendClickExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        try {
            vx3.h hVar = this.f155650t;
            if (hVar != null && (jVar = this.B) != null) {
                hVar.b("finderUsername", jVar.f283967v1);
                this.f155650t.b("finderLiveNoticeId", jVar.f283968w1);
                this.f155650t.a("opType", i16);
                this.f155650t.a("isSimpleFinderLiveNotice", jVar.f283969x1);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("appendClickExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
    }

    public final void g0(int i16) {
        js3.j jVar;
        SnsMethodCalculate.markStartTimeMs("fillAcquireStatusResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "fillAcquireStatusResult, status is " + i16, null);
        this.F = i16;
        Button buttonU = U();
        if (buttonU == null || (jVar = this.B) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "fillAcquireStatusResult, button or mAdLandingFinderLivingNoticeBtnMutiInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("fillAcquireStatusResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            return;
        }
        if (i16 == 513) {
            buttonU.setText(jVar.f283964s1);
            Y();
        } else {
            Z();
        }
        SnsMethodCalculate.markEndTimeMs("fillAcquireStatusResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
    }

    public final void h0() {
        js3.j jVar;
        SnsMethodCalculate.markStartTimeMs("fillLivingStartedText", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        Button buttonU = U();
        if (buttonU == null || (jVar = this.B) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "fillLivingStartedText, button or mAdLandingFinderLivingNoticeBtnMutiInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("fillLivingStartedText", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        } else {
            if (this.E == 2) {
                buttonU.setText(jVar.f283965t1);
                Y();
            }
            SnsMethodCalculate.markEndTimeMs("fillLivingStartedText", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        }
    }

    public final void i0() {
        SnsMethodCalculate.markStartTimeMs("jumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        String strO = s().o();
        String strK = s().k();
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "doBtnClick, uxInfo = " + strO + ", snsId = " + strK, null);
        AdLandingPagesProxy.getInstance().doJumpToFinderProfileUI(this.f155306d, this.B.f283967v1, strO, strK, 5);
        f0(1);
        SnsMethodCalculate.markEndTimeMs("jumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
    }

    public final long j0(String str) {
        SnsMethodCalculate.markStartTimeMs("stringToLong", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        if (str != null) {
            try {
                long j16 = Long.parseLong(str);
                SnsMethodCalculate.markEndTimeMs("stringToLong", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
                return j16;
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "string to long has something wrong!!", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("stringToLong", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        return 0L;
    }

    public final void k0() {
        js3.j jVar;
        SnsMethodCalculate.markStartTimeMs("subscribe", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        nx3.n0 n0VarS = s();
        if (n0VarS == null || (jVar = this.B) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "the page data is null, it can't do anything!!!!!", null);
            SnsMethodCalculate.markEndTimeMs("subscribe", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            return;
        }
        st3.a aVar = new st3.a();
        aVar.d(new n0());
        aVar.c(new l0(this, false));
        ut3.a aVarA = aVar.a();
        if (aVarA != null) {
            Bundle bundle = new Bundle();
            String strT0 = pw3.x0.t0(j0(n0VarS.k()));
            boolean z16 = x8.f182599a;
            bundle.putString("sns_id", strT0 == null ? "" : strT0);
            String strN = n0VarS.n();
            if (TextUtils.isEmpty(strN)) {
                strN = n0VarS.o();
            }
            if (strN == null) {
                strN = "";
            }
            bundle.putString("uxInfo", strN);
            String strA = n0VarS.a();
            if (strA == null) {
                strA = "";
            }
            bundle.putString("adExtInfo", strA);
            String str = jVar.f283967v1;
            if (str == null) {
                str = "";
            }
            bundle.putString("finderUsername", str);
            String str2 = jVar.f283968w1;
            bundle.putString("finderLiveNoticeId", str2 != null ? str2 : "");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "subscribe, snsId is " + strT0 + ", finderUsername is " + jVar.f283967v1 + ", finderLiveNoticeId is " + jVar.f283968w1, null);
            ((vt3.b) aVarA).c(bundle);
        }
        f0(0);
        SnsMethodCalculate.markStartTimeMs("showProgressDialog", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        com.tencent.mm.ui.widget.dialog.r3 r3VarH = this.C;
        if (r3VarH == null) {
            r3VarH = ps3.a.h(this.f155306d, R.string.gga, null);
            this.C = r3VarH;
        }
        if (r3VarH != null && !r3VarH.isShowing()) {
            r3VarH.show();
        }
        SnsMethodCalculate.markEndTimeMs("showProgressDialog", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        SnsMethodCalculate.markEndTimeMs("subscribe", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
    }
}
