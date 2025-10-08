package h21;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaChatToolInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaPluginCodeInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class d5 {
    public static final WxaAttributes$WxaVersionInfo a(String str) {
        boolean z16;
        if (str != null) {
            try {
                z16 = str.length() == 0;
            } catch (JSONException unused) {
                return null;
            }
        }
        if (z16) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = new WxaAttributes$WxaVersionInfo();
        wxaAttributes$WxaVersionInfo.f73023d = 0;
        wxaAttributes$WxaVersionInfo.f73031o = WxaAttributes$WxaVersionModuleInfo.a(jSONObject.optString("module_list"));
        wxaAttributes$WxaVersionInfo.f73036t = WxaAttributes$WxaWidgetInfo.a(jSONObject.optString("widget_list"));
        boolean z17 = !x8.L0(wxaAttributes$WxaVersionInfo.f73031o);
        wxaAttributes$WxaVersionInfo.f73032p = z17;
        wxaAttributes$WxaVersionInfo.f73033q = z17 ? jSONObject.optString("entrance_module") : "";
        wxaAttributes$WxaVersionInfo.f73029m = WxaAttributes$WxaPluginCodeInfo.b(wxaAttributes$WxaVersionInfo.f73036t, jSONObject.optString("separated_plugin_list"), 22);
        wxaAttributes$WxaVersionInfo.f73034r = jSONObject.optString("client_js_ext_info");
        wxaAttributes$WxaVersionInfo.f73027h = jSONObject.optString("device_orientation");
        wxaAttributes$WxaVersionInfo.F = WxaAttributes$WxaChatToolInfo.a(jSONObject.optJSONArray("chat_tools"));
        return wxaAttributes$WxaVersionInfo;
    }
}
