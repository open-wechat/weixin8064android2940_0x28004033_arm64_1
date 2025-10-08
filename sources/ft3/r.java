package ft3;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class r extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        String strOptString;
        String strJ;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        String strOptString2;
        String strOptString3;
        int iOptInt4;
        int iOptInt5;
        String strOptString4;
        boolean zOptBoolean;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
        try {
            strOptString = jSONObject.optString("canvasId");
            boolean z17 = x8.f182599a;
            strJ = "";
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString5 = jSONObject.optString("uxInfo");
            if (strOptString5 != null) {
                strJ = strOptString5;
            }
            iOptInt = jSONObject.optInt("preLoad", 0);
            iOptInt2 = jSONObject.optInt("noStore", 0);
            iOptInt3 = jSONObject.optInt("openFirstSightVoice", 0);
            strOptString2 = jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
            strOptString3 = jSONObject.optString("adInfoXml");
            iOptInt4 = jSONObject.optInt("fromOuterIndex");
            iOptInt5 = jSONObject.optInt(oa.b.SOURCE, 31);
            strOptString4 = jSONObject.optString("canvasDynamicInfo");
            zOptBoolean = jSONObject.optBoolean("halfPage", false);
        } catch (Throwable th6) {
            m2.n("LiteAppJsApiOpenAdCanvas", th6, "open ad canvas", new Object[0]);
        }
        if (this.f134947f == null) {
            m2.e("LiteAppJsApiOpenAdCanvas", "the invokeCallback is null!!", null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
            return;
        }
        if (x8.K0(strOptString)) {
            m2.e("LiteAppJsApiOpenAdCanvas", "data not has key canvasId", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1706, 26);
            this.f134947f.a("canvasId is null or nil");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1706, 27);
        if (!TextUtils.isEmpty(strJ)) {
            pw3.l0.w(strJ);
        } else if (!TextUtils.isEmpty(strOptString3)) {
            strJ = pw3.l0.J(strOptString3);
        }
        String str2 = strJ;
        boolean z18 = true;
        if (iOptInt == 1) {
            m2.j("LiteAppJsApiOpenAdCanvas", "do preload", null);
            ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).da(x8.E1(strOptString), str2, strOptString4, false, false);
        } else {
            Object objC = c();
            if (objC == null) {
                m2.e("LiteAppJsApiOpenAdCanvas", "the context is null ", null);
                this.f134947f.a("the context is null!!");
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
                return;
            }
            cw3.p0 p0Var = new cw3.p0();
            p0Var.f206600a = zOptBoolean;
            if (objC instanceof qs3.x) {
                boolean zOptBoolean2 = jSONObject.optBoolean("openInHalfScreen", false);
                qs3.l lVarV4 = ((qs3.x) objC).v4();
                if (lVarV4 != null) {
                    p0Var.f206600a = lVarV4.s() && zOptBoolean2;
                    p0Var.f206601b = lVarV4.s();
                    p0Var.f206603d = lVarV4.r();
                }
            }
            p0Var.f206606g = strOptString4;
            p0Var.f206604e = iOptInt5;
            if (iOptInt3 != 1) {
                z18 = false;
            }
            p0Var.f206607h = z18;
            p0Var.f206605f = strOptString2;
            p0Var.f206608i = iOptInt2;
            p0Var.f206609j = iOptInt4;
            ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).aa(c(), x8.E1(strOptString), str2, p0Var);
        }
        this.f134947f.b();
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        SnsMethodCalculate.markStartTimeMs("runModel", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
        SnsMethodCalculate.markEndTimeMs("runModel", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiOpenAdCanvas");
        return 1;
    }
}
