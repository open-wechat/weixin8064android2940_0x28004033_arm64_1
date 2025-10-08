package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q9 implements au3.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oa f160348a;

    public q9(oa oaVar) {
        this.f160348a = oaVar;
    }

    @Override // au3.k
    public void a(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$11");
        if (adClickActionInfo != null) {
            oa oaVar = this.f160348a;
            if (oa.i(oaVar) != null) {
                int i16 = adClickActionInfo.f152821b;
                if (i16 == 2) {
                    if (TextUtils.isEmpty(oa.i(oaVar).getText().toString())) {
                        oa.i(oaVar).setText(oa.k(oaVar).btnTitle);
                    }
                    new da(oa.i(oaVar), adClickActionInfo.B, adClickActionInfo.A, oa.k(oaVar).btnTitle).execute(new Void[0]);
                } else if (i16 == 13) {
                    SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    oaVar.z();
                    SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                } else if (i16 != 16) {
                    if (i16 != 6) {
                        if (i16 == 7) {
                            String str = adClickActionInfo.Q;
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                oa.i(oaVar).setText(str);
                            }
                        }
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(adClickActionInfo.f152849p)) {
                        oa.i(oaVar).setTextColor(-7829368);
                        oa.i(oaVar).setText(adClickActionInfo.f152849p);
                        oa.i(oaVar).setEnabled(false);
                        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                        oaVar.v(false);
                        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                        oaVar.x();
                        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    }
                } else if (oa.l(oaVar) != null && adClickActionInfo.f152844m0 != null) {
                    String strD = nr3.d.d(pw3.x0.t0(oa.l(oaVar).field_snsId), adClickActionInfo.f152844m0);
                    SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    oaVar.C(strD);
                    SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                }
                SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$11");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", "adCardActionBtnInfo or mActionBtn is null, can not updateActionBtnTitle", null);
        SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$11");
    }
}
