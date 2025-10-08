package iv2;

import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.gr3;
import wq4.hr3;

/* loaded from: classes.dex */
public class w extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("appID");
        String strOptString2 = jSONObject.optString("schemeUrl");
        String strOptString3 = jSONObject.optString("parameter");
        String strOptString4 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        String strOptString5 = jSONObject.optString("signature");
        int iOptInt = jSONObject.optInt("alertType");
        String strOptString6 = jSONObject.optString("extInfo");
        String strOptString7 = jSONObject.optString("sourceInfo");
        String strOptString8 = jSONObject.optString("bizInfo");
        Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("checkLaunchApp", true));
        Boolean boolValueOf2 = Boolean.valueOf(jSONObject.optBoolean("disableOpenId", false));
        m2.j("LiteAppJsApiLaunchApplication", "doLaunchApplication, appid : %s, scheme : %s, extinfo:[%s], parameter : %s, pkg:%s, signature:%s disableOpenId:%b", strOptString, strOptString2, strOptString6, strOptString3, strOptString4, strOptString5, boolValueOf2);
        if (x8.K0(strOptString) && x8.K0(strOptString2) && x8.K0(strOptString4)) {
            m2.e("LiteAppJsApiLaunchApplication", "appid and scheme is null or nil", null);
            this.f134947f.a("fail");
            return;
        }
        String strOptString9 = jSONObject.optString("preVerifyAppId");
        String strOptString10 = jSONObject.optString("currentUrl");
        Bundle bundle = new Bundle();
        try {
            bundle.putString("current_page_url", URLEncoder.encode(strOptString10, rv.f32703b));
        } catch (UnsupportedEncodingException unused) {
        }
        bundle.putString("current_page_appid", strOptString9);
        bundle.putString("current_page_biz_info", strOptString8);
        bundle.putString("current_page_source_info", strOptString7);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gr3();
        lVar.f66575b = new hr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/checklaunchapp";
        lVar.f66577d = 1125;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        gr3 gr3Var = (gr3) oVarA.f66620a.f66594a;
        gr3Var.f400208d = strOptString9;
        gr3Var.f400209e = strOptString;
        gr3Var.f400210f = 0;
        gr3Var.f400211g = strOptString10;
        gr3Var.f400212h = strOptString2;
        gr3Var.f400213i = iOptInt;
        gr3Var.f400214m = 0;
        gr3Var.f400217p = strOptString4;
        m2.j("LiteAppJsApiLaunchApplication", "run cgi to check(appId : %s, toAppId : %s, scene : %s, url : %s, schemeUrl : %s, alertType : %s)", strOptString9, strOptString, 0, gr3Var.f400211g, gr3Var.f400212h, Integer.valueOf(gr3Var.f400213i));
        c3.d(oVarA, new v(this, boolValueOf, strOptString2, bundle, strOptString4, strOptString5, strOptString3, strOptString6, strOptString, boolValueOf2), false);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
