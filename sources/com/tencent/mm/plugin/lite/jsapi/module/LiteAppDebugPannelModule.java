package com.tencent.mm.plugin.lite.jsapi.module;

import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.plugin.lite.config.LiteAppConfigModel;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo;
import com.tencent.mm.storage.z2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.w6;
import gl.d4;
import ic.b;
import ic.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tc.k;

/* loaded from: classes12.dex */
public class LiteAppDebugPannelModule extends c {
    @b(uiThread = false)
    public JSONArray getLiteAppConfigList() throws JSONException {
        ArrayList<LiteAppConfigInfo> liteAppConfigInfoList = LiteAppConfigMgr.getInstance().getLiteAppConfigInfoList();
        JSONArray jSONArray = new JSONArray();
        if (liteAppConfigInfoList != null && !liteAppConfigInfoList.isEmpty()) {
            try {
                Iterator<LiteAppConfigInfo> it = liteAppConfigInfoList.iterator();
                while (it.hasNext()) {
                    LiteAppConfigInfo next = it.next();
                    if (!next.field_appId.equals(LiteAppConfigMgr.LITE_APP_GLOBAL_CONFIG)) {
                        LiteAppConfigModel configModel = LiteAppConfigMgr.getInstance().getConfigModel(next.field_appId);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("appId", next.field_appId);
                        jSONObject.put("config", configModel.toString());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    @b(uiThread = false)
    public JSONArray getLiteAppList() throws JSONException {
        List<WxaLiteAppInfo> listZ = z0.r().z();
        JSONArray jSONArray = new JSONArray();
        for (WxaLiteAppInfo wxaLiteAppInfo : listZ) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", wxaLiteAppInfo.appId);
                jSONObject.put(d4.COL_UPDATETIME, wxaLiteAppInfo.updateTime);
                jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, LiteAppCenter.getLiteAppVersion(wxaLiteAppInfo.path, wxaLiteAppInfo.appId, wxaLiteAppInfo.signatureKey));
                jSONObject.put("versionType", LiteAppCenter.getLiteAppVersionType(wxaLiteAppInfo.path, wxaLiteAppInfo.appId, wxaLiteAppInfo.signatureKey));
                jSONObject.put("type", wxaLiteAppInfo.type);
                jSONObject.put("md5", wxaLiteAppInfo.f27545md5);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = z0.r().s(null);
        if (wxaLiteAppBaselibInfoS != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("appId", LiteAppCenter.LITE_APP_BASE_LIB);
                jSONObject2.put(d4.COL_UPDATETIME, wxaLiteAppBaselibInfoS.updateTime);
                jSONObject2.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, wxaLiteAppBaselibInfoS.version);
                jSONObject2.put("type", wxaLiteAppBaselibInfoS.type);
                jSONObject2.put("md5", wxaLiteAppBaselibInfoS.f27544md5);
                jSONArray.put(jSONObject2);
            } catch (JSONException unused2) {
            }
        }
        return jSONArray;
    }

    @b(uiThread = false)
    public boolean removeLiteApp(String str) {
        if (str.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
            z0.r().I(z0.r().s(null));
            WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma(LiteAppCenter.LITE_APP_BASE_LIB, FlattProperty.PROC_MM);
            if (wxUdrResourceMa != null && wxUdrResourceMa.type == 1 && w6.k(wxUdrResourceMa.f184884m)) {
                w6.h(wxUdrResourceMa.f184884m);
            }
        } else {
            z0.r().J(z0.r().x(str, null));
            k.a(z2.f184813c + "/pkg/" + str);
            WxUdrResource wxUdrResourceMa2 = ((r0) ((e0) n0.c(e0.class))).ma(str, FlattProperty.PROC_MM);
            if (wxUdrResourceMa2 != null && wxUdrResourceMa2.type == 1 && w6.k(wxUdrResourceMa2.f184884m)) {
                w6.h(wxUdrResourceMa2.f184884m);
            }
        }
        return true;
    }
}
