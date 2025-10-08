package r61;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 45;
    private static final String NAME = "reportAction";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws UnsupportedEncodingException {
        int i17;
        String strEncode;
        String strEncode2;
        String strEncode3;
        String str;
        String strEncode4;
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("value");
        m2.j("MicroMsg.JsApiReportAction", "doReportActionInfo, actionKey =  %s, actionValue =  %s", strOptString, strOptString2);
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            m2.e("MicroMsg.JsApiReportAction", "doReportActionInfo, actionKey or actionValue is null", null);
            lVar.a(i16, o("fail"));
            return;
        }
        if (strOptString.length() <= 0 || strOptString.length() > 32 || strOptString2.length() <= 0 || strOptString2.length() > 1024) {
            m2.e("MicroMsg.JsApiReportAction", "doReportActionInfo, actionKey or actionValue size is bad", null);
            lVar.a(i16, o("fail"));
            return;
        }
        String appId = lVar.getAppId();
        if (TextUtils.isEmpty(appId)) {
            m2.e("MicroMsg.JsApiReportAction", "doReportActionInfo, appId is empty", null);
            lVar.a(i16, o("fail"));
            return;
        }
        m2.j("MicroMsg.JsApiReportAction", "doReportActionInfo, appId %s", appId);
        if (w4.s(lVar.getContext())) {
            i17 = w4.y(lVar.getContext()) ? 1 : w4.r(lVar.getContext()) ? 5 : w4.q(lVar.getContext()) ? 4 : w4.p(lVar.getContext()) ? 3 : w4.o(lVar.getContext()) ? 2 : 0;
            m2.j("MicroMsg.JsApiReportAction", "doReportActionInfo, get networkType %d", Integer.valueOf(i17));
        } else {
            i17 = 0;
        }
        long jI1 = x8.i1();
        try {
            strEncode2 = URLEncoder.encode("", rv.f32703b);
            try {
                strEncode3 = URLEncoder.encode("", rv.f32703b);
                try {
                    strEncode = URLEncoder.encode(strOptString, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    e = e16;
                    strEncode = "";
                }
            } catch (UnsupportedEncodingException e17) {
                e = e17;
                strEncode = "";
                strEncode3 = strEncode;
            }
        } catch (UnsupportedEncodingException e18) {
            e = e18;
            strEncode = "";
            strEncode2 = strEncode;
            strEncode3 = strEncode2;
        }
        try {
            strEncode4 = URLEncoder.encode(strOptString2, rv.f32703b);
            str = strEncode;
        } catch (UnsupportedEncodingException e19) {
            e = e19;
            m2.n("MicroMsg.JsApiReportAction", e, "", new Object[0]);
            str = strEncode;
            strEncode4 = "";
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13579, appId, Integer.valueOf(i17), strEncode2, strEncode3, "", str, strEncode4, Long.valueOf(jI1), Long.valueOf(jI1));
            lVar.a(i16, o("ok"));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13579, appId, Integer.valueOf(i17), strEncode2, strEncode3, "", str, strEncode4, Long.valueOf(jI1), Long.valueOf(jI1));
        lVar.a(i16, o("ok"));
    }
}
