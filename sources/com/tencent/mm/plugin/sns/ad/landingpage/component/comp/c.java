package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class c implements bv3.r0 {

    /* renamed from: a */
    public String f153038a;

    /* renamed from: b */
    public String f153039b;

    /* renamed from: c */
    public String f153040c;

    /* renamed from: d */
    public String f153041d;

    /* renamed from: e */
    public String f153042e;

    /* renamed from: f */
    public final int f153043f;

    /* renamed from: g */
    public final String f153044g;

    /* renamed from: h */
    public int f153045h;

    /* renamed from: i */
    public final int f153046i;

    public c(int i16, String str) {
        this.f153046i = -1;
        this.f153043f = i16;
        boolean z16 = x8.f182599a;
        this.f153044g = str == null ? "" : str;
    }

    public final void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExt", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("appId", this.f153041d);
                jSONObject.putOpt("stockId", this.f153042e);
                jSONObject.putOpt("result", Integer.valueOf(this.f153043f));
                jSONObject.putOpt("msg", this.f153044g);
                jSONObject.putOpt(oa.b.SOURCE, Integer.valueOf(this.f153045h));
                jSONObject.putOpt("actionType", Integer.valueOf(this.f153046i));
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillExt", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        return "sns_ad_native_landing_page_coupon";
    }

    @Override // bv3.r0
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        JSONObject jSONObject = new JSONObject();
        SnsMethodCalculate.markStartTimeMs("fillContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        try {
            jSONObject.putOpt("snsid", this.f153038a);
            jSONObject.putOpt("uxinfo", this.f153039b);
            jSONObject.putOpt("adExtInfo", this.f153040c);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.putOpt("extInfo", jSONObject2);
            a(jSONObject2);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        String string = jSONObject.toString();
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
        return string;
    }

    public c(f fVar, int i16, String str, int i17) {
        String strT0;
        this.f153046i = -1;
        if (fVar != null) {
            nx3.n0 n0VarS = fVar.s();
            if (n0VarS != null) {
                String strK = n0VarS.k();
                SnsMethodCalculate.markStartTimeMs("convertSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
                try {
                    strT0 = pw3.x0.t0(pw3.l0.u0(strK));
                    SnsMethodCalculate.markEndTimeMs("convertSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("convertSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp$AdCouponChannelReportData");
                    strT0 = "";
                }
                this.f153038a = strT0;
                String strA = n0VarS.a();
                boolean z16 = x8.f182599a;
                this.f153040c = strA == null ? "" : strA;
                String strN = n0VarS.n();
                strN = strN == null ? "" : strN;
                this.f153039b = strN;
                if (TextUtils.isEmpty(strN)) {
                    String strO = n0VarS.o();
                    this.f153039b = strO == null ? "" : strO;
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingCouponCardBtnComp");
            js3.b bVar = fVar.B;
            if (bVar != null) {
                this.f153041d = bVar.f283920s1;
                this.f153042e = bVar.f283921t1;
            }
        }
        this.f153045h = 0;
        this.f153043f = i16;
        boolean z17 = x8.f182599a;
        this.f153044g = str == null ? "" : str;
        this.f153046i = i17;
    }
}
