package com.tencent.mm.plugin.lite.config;

import android.os.Bundle;
import com.google.gson.i;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo;
import com.tencent.mm.plugin.lite.storage.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class LiteAppConfigMgr {
    public static final String KEY_LITE_APP_CONFIG_INFO = "LiteAppConfigInfo";
    public static final String KEY_LITE_APP_CONFIG_INFO_LIST = "LiteAppConfigInfoList";
    public static final String LITE_APP_GLOBAL_CONFIG = "wxaliteglobalconfig";
    static final String TAG = "LiteApp.LiteAppConfigMgr";
    private static volatile LiteAppConfigMgr instance;

    private LiteAppConfigMgr() {
    }

    public static LiteAppConfigMgr getInstance() {
        if (instance == null) {
            synchronized (LiteAppConfigMgr.class) {
                if (instance == null) {
                    instance = new LiteAppConfigMgr();
                }
            }
        }
        return instance;
    }

    private JSONObject mergeConfigJson(JSONObject... jSONObjectArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            jSONObject = mergeJsonObjects(jSONObject, jSONObject2);
        }
        return jSONObject;
    }

    private JSONObject mergeJsonObjects(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        try {
            JSONObject jSONObject3 = new JSONObject(jSONObject.toString());
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject3.has(next)) {
                    Object obj2 = jSONObject3.get(next);
                    if ((obj2 instanceof JSONObject) && (obj instanceof JSONObject)) {
                        jSONObject3.put(next, mergeJsonObjects((JSONObject) obj2, (JSONObject) obj));
                    }
                } else {
                    jSONObject3.put(next, obj);
                }
            }
            return jSONObject3;
        } catch (Exception e16) {
            m2.e(TAG, "mergeJsonObjects exception " + e16.toString(), null);
            return null;
        }
    }

    public HashMap<String, LiteAppConfigModel> getAllConfigModel() {
        HashMap<String, LiteAppConfigModel> map = new HashMap<>();
        ArrayList<LiteAppConfigInfo> liteAppConfigInfoList = getLiteAppConfigInfoList();
        if (liteAppConfigInfoList == null) {
            return map;
        }
        Iterator<LiteAppConfigInfo> it = liteAppConfigInfoList.iterator();
        while (it.hasNext()) {
            LiteAppConfigInfo next = it.next();
            try {
                map.put(next.field_appId, (LiteAppConfigModel) new i().b(next.field_configJson, LiteAppConfigModel.class));
            } catch (Exception e16) {
                m2.e(TAG, e16.toString(), null);
                removeLiteAppConfigInfo(next.field_appId);
            }
        }
        return map;
    }

    public LiteAppConfigModel getConfigModel(String str) {
        LiteAppConfigInfo liteAppConfigInfo = getLiteAppConfigInfo(str);
        LiteAppConfigModel liteAppConfigModel = new LiteAppConfigModel();
        if (liteAppConfigInfo == null || x8.K0(liteAppConfigInfo.field_configJson)) {
            return liteAppConfigModel;
        }
        try {
            return (LiteAppConfigModel) new i().b(liteAppConfigInfo.field_configJson, LiteAppConfigModel.class);
        } catch (Exception e16) {
            m2.e(TAG, e16.toString(), null);
            removeLiteAppConfigInfo(liteAppConfigInfo.field_appId);
            return liteAppConfigModel;
        }
    }

    public LiteAppEngineConfigModel getEngineConfigModel() {
        LiteAppConfigInfo liteAppEngineConfigInfo = getLiteAppEngineConfigInfo();
        LiteAppEngineConfigModel liteAppEngineConfigModel = new LiteAppEngineConfigModel();
        if (liteAppEngineConfigInfo == null) {
            return liteAppEngineConfigModel;
        }
        try {
            return liteAppEngineConfigInfo.field_dynamicConfigPath != null ? (LiteAppEngineConfigModel) new i().b(w6.N(liteAppEngineConfigInfo.field_dynamicConfigPath), LiteAppEngineConfigModel.class) : liteAppEngineConfigModel;
        } catch (Exception e16) {
            m2.e(TAG, e16.toString(), null);
            removeLiteAppConfigInfo("engineConfig");
            return liteAppEngineConfigModel;
        }
    }

    public LiteAppConfigInfo getLiteAppConfigInfo(String str) {
        try {
            Bundle bundleA = n.a("getLiteAppConfigInfo", str, null);
            if (bundleA != null) {
                bundleA.setClassLoader(LiteAppConfigInfo.class.getClassLoader());
                return (LiteAppConfigInfo) bundleA.getParcelable(KEY_LITE_APP_CONFIG_INFO);
            }
        } catch (Exception e16) {
            m2.e(TAG, "getLiteAppConfigInfo error: " + e16.toString(), null);
        }
        return null;
    }

    public ArrayList<LiteAppConfigInfo> getLiteAppConfigInfoList() {
        Bundle bundleA = n.a("getLiteAppConfigList", null, null);
        if (bundleA != null) {
            return bundleA.getParcelableArrayList(KEY_LITE_APP_CONFIG_INFO_LIST);
        }
        return null;
    }

    public LiteAppConfigInfo getLiteAppEngineConfigInfo() {
        Bundle bundleA = n.a("getLiteAppConfigInfo", "engineConfig", null);
        if (bundleA != null) {
            return (LiteAppConfigInfo) bundleA.getParcelable(KEY_LITE_APP_CONFIG_INFO);
        }
        return null;
    }

    public LiteAppConfigInfo getLiteAppGlobalConfigInfo() {
        Bundle bundleA = n.a("getLiteAppConfigInfo", LITE_APP_GLOBAL_CONFIG, null);
        if (bundleA != null) {
            return (LiteAppConfigInfo) bundleA.getParcelable(KEY_LITE_APP_CONFIG_INFO);
        }
        return null;
    }

    public void insertLiteAppConfigInfo(LiteAppConfigInfo liteAppConfigInfo) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(KEY_LITE_APP_CONFIG_INFO, liteAppConfigInfo);
        n.a("insertLiteAppConfigInfo", liteAppConfigInfo.field_appId, bundle);
    }

    public void mergeConfig(String str) {
        try {
            LiteAppConfigInfo liteAppGlobalConfigInfo = getLiteAppGlobalConfigInfo();
            JSONObject jSONObject = new JSONObject();
            if (liteAppGlobalConfigInfo != null && !x8.K0(liteAppGlobalConfigInfo.field_dynamicConfigPath) && w6.k(liteAppGlobalConfigInfo.field_dynamicConfigPath)) {
                JSONObject jSONObject2 = new JSONObject(w6.N(liteAppGlobalConfigInfo.field_dynamicConfigPath));
                jSONObject = jSONObject2.has(str) ? jSONObject2.getJSONObject(str) : new JSONObject();
            }
            LiteAppConfigInfo liteAppConfigInfo = getLiteAppConfigInfo(str);
            WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            if (liteAppConfigInfo == null) {
                liteAppConfigInfo = new LiteAppConfigInfo();
                liteAppConfigInfo.field_appId = str;
            } else if (!x8.K0(liteAppConfigInfo.field_dynamicConfigPath) && w6.k(liteAppConfigInfo.field_dynamicConfigPath)) {
                jSONObject4 = new JSONObject(w6.N(liteAppConfigInfo.field_dynamicConfigPath));
            }
            if (wxaLiteAppInfoX != null) {
                String str2 = p2.d(str, wxaLiteAppInfoX.patchId, wxaLiteAppInfoX.f27545md5) + "/pkg/config.json";
                if (w6.k(str2)) {
                    liteAppConfigInfo.field_packageConfigPath = str2;
                    jSONObject3 = new JSONObject(w6.N(str2));
                }
            }
            liteAppConfigInfo.field_configJson = mergeConfigJson(jSONObject4, jSONObject, jSONObject3).toString();
            insertLiteAppConfigInfo(liteAppConfigInfo);
        } catch (Exception e16) {
            m2.e(TAG, "mergeConfig exception: " + e16.toString(), null);
        }
    }

    public void mergeGlobalConfig() throws JSONException {
        try {
            LiteAppConfigInfo liteAppGlobalConfigInfo = getLiteAppGlobalConfigInfo();
            JSONObject jSONObject = new JSONObject();
            if (liteAppGlobalConfigInfo != null && !x8.K0(liteAppGlobalConfigInfo.field_dynamicConfigPath) && w6.k(liteAppGlobalConfigInfo.field_dynamicConfigPath)) {
                jSONObject = new JSONObject(w6.N(liteAppGlobalConfigInfo.field_dynamicConfigPath));
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                LiteAppConfigInfo liteAppConfigInfo = getLiteAppConfigInfo(next);
                WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(next, null);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                if (liteAppConfigInfo == null) {
                    liteAppConfigInfo = new LiteAppConfigInfo();
                    liteAppConfigInfo.field_appId = next;
                } else if (!x8.K0(liteAppConfigInfo.field_dynamicConfigPath) && w6.k(liteAppConfigInfo.field_dynamicConfigPath)) {
                    jSONObject4 = new JSONObject(w6.N(liteAppConfigInfo.field_dynamicConfigPath));
                }
                if (wxaLiteAppInfoX != null) {
                    String str = p2.d(next, wxaLiteAppInfoX.patchId, wxaLiteAppInfoX.f27545md5) + "/pkg/config.json";
                    if (w6.k(str)) {
                        liteAppConfigInfo.field_packageConfigPath = str;
                        jSONObject3 = new JSONObject(w6.N(str));
                    }
                }
                liteAppConfigInfo.field_configJson = mergeConfigJson(jSONObject4, jSONObject2, jSONObject3).toString();
                insertLiteAppConfigInfo(liteAppConfigInfo);
            }
        } catch (Exception e16) {
            m2.e(TAG, "mergeConfig exception: " + e16.toString(), null);
        }
    }

    public void removeLiteAppConfigInfo(String str) {
        n.a("removeLiteAppConfigInfo", str, null);
    }
}
