package i61;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class t implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e {

    /* renamed from: a */
    public final /* synthetic */ u f267277a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f267278b;

    /* renamed from: c */
    public final /* synthetic */ int f267279c;

    public t(u uVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f267277a = uVar;
        this.f267278b = lVar;
        this.f267279c = i16;
    }

    public void a(int i16, String str, String str2, int i17, int i18) throws JSONException {
        String str3;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView", "onCapture ret:" + i16 + ", path:" + str + ", errMsg:" + str2 + ", width:" + i17 + ", height:" + i18, null);
        int i19 = this.f267279c;
        u uVar = this.f267277a;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f267278b;
        if (i16 != 0 || str == null) {
            String str4 = "fail:" + str2;
            uVar.getClass();
            str3 = TextUtils.isEmpty(str4) ? "fail:internal error" : str4;
            if (str3 == null) {
                str3 = "";
            }
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i19, uVar.u(str3, jSONObject));
            return;
        }
        HashMap map = new HashMap();
        String strC = u.C(uVar, lVar, str);
        if (strC != null) {
            map.put("tempImagePath", strC);
            map.put("width", Integer.valueOf(i17));
            map.put("height", Integer.valueOf(i18));
            uVar.getClass();
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            lVar.a(i19, uVar.t("ok", map));
            return;
        }
        uVar.getClass();
        str3 = TextUtils.isEmpty("fail:failed to create local id") ? "fail:internal error" : "fail:failed to create local id";
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i19, uVar.u(str3, jSONObject2));
    }

    public void b(int i16, String str) throws JSONException {
        String str2;
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView", "onStartRecord, ret:" + i16 + ", errMsg:" + str, null);
        u uVar = this.f267277a;
        int i17 = this.f267279c;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f267278b;
        if (i16 == 0) {
            uVar.getClass();
            String str3 = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str3 != null ? str3 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i17, uVar.u(str2, jSONObject));
            return;
        }
        String str5 = "fail:" + str;
        uVar.getClass();
        if (TextUtils.isEmpty(str5)) {
            str5 = "fail:internal error";
        }
        str2 = str5 != null ? str5 : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i17, uVar.u(str2, jSONObject2));
    }
}
