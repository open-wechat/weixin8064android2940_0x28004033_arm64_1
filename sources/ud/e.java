package ud;

import android.util.ArrayMap;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appcache.ua;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lud/e;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f0;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class e implements f0 {

    /* renamed from: d, reason: collision with root package name */
    public final ge.n f372147d;

    /* renamed from: e, reason: collision with root package name */
    public JSONArray f372148e;

    public e(ge.n rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f372147d = rt5;
    }

    public final int a(String pluginId) {
        JSONArray jSONArrayOptJSONArray;
        WxaPkgWrappingInfo wxaPkgWrappingInfo;
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap;
        boolean z16 = true;
        if (pluginId == null || pluginId.length() == 0) {
            return 0;
        }
        AppBrandSysConfigLU appBrandSysConfigLUI0 = this.f372147d.i0();
        if (appBrandSysConfigLUI0 != null && (wxaPkgWrappingInfo = appBrandSysConfigLUI0.f258277r) != null && (wxaRuntimeModulePluginListMap = wxaPkgWrappingInfo.f71041i) != null) {
            kotlin.jvm.internal.o.g(pluginId, "pluginId");
            ArrayMap arrayMap = wxaRuntimeModulePluginListMap.f71044e;
            if (arrayMap == null) {
                kotlin.jvm.internal.o.o("mSecondaryMap");
                throw null;
            }
            LinkedList linkedList = (LinkedList) arrayMap.get(new ua(pluginId));
            WxaPluginPkgInfo wxaPluginPkgInfo = linkedList != null ? (WxaPluginPkgInfo) n0.X(linkedList) : null;
            if (wxaPluginPkgInfo != null) {
                return wxaPluginPkgInfo.pkgVersion();
            }
        }
        if (this.f372148e == null) {
            String str = this.f372147d.a0().N.f73034r;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                jSONArrayOptJSONArray = new JSONArray();
            } else {
                try {
                    jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("call_plugin_info");
                    kotlin.jvm.internal.o.d(jSONArrayOptJSONArray);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.AppBrandRuntimePluginInfoConfig", "getPluginInnerVersion(appId:" + pluginId + ") parse call_plugin_info get exception:" + e16, null);
                    return 0;
                }
            }
            this.f372148e = jSONArrayOptJSONArray;
        }
        JSONArray jSONArray = this.f372148e;
        if (jSONArray == null) {
            kotlin.jvm.internal.o.o("call_plugin_info");
            throw null;
        }
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONArray jSONArray2 = this.f372148e;
            if (jSONArray2 == null) {
                kotlin.jvm.internal.o.o("call_plugin_info");
                throw null;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i16);
            if (kotlin.jvm.internal.o.b(pluginId, jSONObjectOptJSONObject.optString("plugin_id"))) {
                return jSONObjectOptJSONObject.optInt("inner_version");
            }
        }
        return 0;
    }
}
