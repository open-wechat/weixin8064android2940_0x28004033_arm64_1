package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t0 {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    public final JSONObject a(com.tencent.mm.plugin.appbrand.jsapi.l service, String moduleName, JSONObject data) throws JSONException {
        WxaPkgWrappingInfo wxaPkgWrappingInfo;
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap;
        List<WxaPluginPkgInfo> listB;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        kotlin.jvm.internal.o.g(data, "data");
        AppBrandSysConfigLU appBrandSysConfigLU = (AppBrandSysConfigLU) service.b(AppBrandSysConfigLU.class);
        if (appBrandSysConfigLU != null && (wxaPkgWrappingInfo = appBrandSysConfigLU.f258277r) != null && (wxaRuntimeModulePluginListMap = wxaPkgWrappingInfo.f71041i) != null && (listB = wxaRuntimeModulePluginListMap.b(moduleName)) != null) {
            JSONArray jSONArray = new JSONArray();
            for (WxaPluginPkgInfo wxaPluginPkgInfo : listB) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("plugin_id", wxaPluginPkgInfo.provider);
                jSONObject.put("custom_version", wxaPluginPkgInfo.stringVersion);
                jSONObject.put("prefix_path", wxaPluginPkgInfo.prefixPath);
                jSONObject.put("inner_version", wxaPluginPkgInfo.version);
                jSONArray.put(jSONObject);
            }
            data.put("separatedPlugins", jSONArray);
        }
        return data;
    }
}
