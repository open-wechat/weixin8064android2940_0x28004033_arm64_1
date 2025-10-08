package gx;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.downloader.model.r2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes.dex */
public class e2 extends bv4.w implements hx.p1 {
    public void aa(Context context, JSONObject jSONObject, hx.o1 o1Var) {
        Context context2 = context == null ? a3.f181960a : context;
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("schemeUrl");
        String strOptString3 = jSONObject.optString("parameter");
        String strOptString4 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        String strOptString5 = jSONObject.optString("signature");
        String strOptString6 = jSONObject.optString("extInfo");
        String strOptString7 = jSONObject.optString("sourceInfo");
        String strOptString8 = jSONObject.optString("bizInfo");
        int iOptInt = jSONObject.optInt("showType");
        m2.j("MicroMsg.MBJsApiGameDownloadManager", "doLaunchApplication, appid : %s, scheme : %s, extinfo:[%s], parameter : %s, pkg:%s, signature:%s", strOptString, strOptString2, strOptString6, strOptString3, strOptString4, strOptString5);
        if (x8.K0(strOptString) && x8.K0(strOptString2) && x8.K0(strOptString4)) {
            m2.e("MicroMsg.MBJsApiGameDownloadManager", "appid and scheme is null or nil", null);
            o1Var.d(809, "appid and scheme is null or nil");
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
        iv4.a.a(new r2(o1Var, strOptString2, context2, iOptInt, bundle, strOptString4, strOptString5, strOptString3, strOptString6, strOptString));
    }
}
