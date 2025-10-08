package h21;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class s {
    public static final void a(String appId, JSONObject injectConfig) {
        JSONArray jSONArrayOptJSONArray;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(injectConfig, "injectConfig");
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        JSONObject jSONObjectOptJSONObject = injectConfig.optJSONObject("tabBar");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                jSONArrayOptJSONArray.getJSONObject(i16).remove("iconData");
                jSONArrayOptJSONArray.getJSONObject(i16).remove("selectedIconData");
            }
        }
        JSONArray jSONArrayOptJSONArray2 = injectConfig.optJSONArray("subPackages");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i17 = 0; i17 < length2; i17++) {
                jSONArrayOptJSONArray2.getJSONObject(i17).remove("pages");
            }
        }
        JSONArray jSONArrayOptJSONArray3 = injectConfig.optJSONArray("subpackages");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i18 = 0; i18 < length3; i18++) {
                jSONArrayOptJSONArray3.getJSONObject(i18).remove("pages");
            }
        }
        injectConfig.remove(WxaLiteAppInfo.KEY_PAGE);
        injectConfig.remove("preloadRule");
        injectConfig.remove("preloadResources");
        injectConfig.remove("preloadSubpackages");
        injectConfig.remove("manualSplashScreen");
        injectConfig.remove("useCommandBuffer");
        injectConfig.remove("permission");
        injectConfig.remove("navigateToMiniProgramAppIdList");
        System.currentTimeMillis();
    }
}
