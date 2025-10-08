package cf;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import o51.n1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class a {
    public static Bundle a(JSONObject jSONObject) {
        Bundle bundleA = n1.a(jSONObject);
        try {
            if (jSONObject.has("referrer")) {
                bundleA.putString("referrer", jSONObject.getString("referrer"));
            }
        } catch (JSONException e16) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePlayerParams param=%s exp=%s", "referrer", e16.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY)) {
                bundleA.putBoolean(V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY, jSONObject.getBoolean(V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY));
            }
        } catch (JSONException e17) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePlayerParams param=%s exp=%s", V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY, e17.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.IS_VOIP)) {
                bundleA.putBoolean(V2TXJSAdapterConstants.IS_VOIP, jSONObject.getBoolean(V2TXJSAdapterConstants.IS_VOIP));
            }
        } catch (JSONException e18) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePlayerParams param=%s exp=%s", V2TXJSAdapterConstants.IS_VOIP, e18.getLocalizedMessage());
        }
        return bundleA;
    }

    public static Bundle b(JSONObject jSONObject) {
        Bundle bundleB = n1.b(jSONObject);
        try {
            if (jSONObject.has("customEffect")) {
                bundleB.putBoolean("customEffect", jSONObject.getBoolean("customEffect"));
            }
        } catch (JSONException e16) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePusherParams param=%s exp=%s", "customEffect", e16.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("skinWhiteness")) {
                bundleB.putFloat("skinWhiteness", BigDecimal.valueOf(jSONObject.getDouble("skinWhiteness")).floatValue());
            }
        } catch (JSONException e17) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePusherParams param=%s exp=%s", "skinWhiteness", e17.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("skinSmoothness")) {
                bundleB.putFloat("skinSmoothness", BigDecimal.valueOf(jSONObject.getDouble("skinSmoothness")).floatValue());
            }
        } catch (JSONException e18) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePusherParams param=%s exp=%s", "skinSmoothness", e18.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("faceThinness")) {
                bundleB.putFloat("faceThinness", BigDecimal.valueOf(jSONObject.getDouble("faceThinness")).floatValue());
            }
        } catch (JSONException e19) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePusherParams param=%s exp=%s", "faceThinness", e19.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("eyeBigness")) {
                bundleB.putFloat("eyeBigness", BigDecimal.valueOf(jSONObject.getDouble("eyeBigness")).floatValue());
            }
        } catch (JSONException e26) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePusherParams param=%s exp=%s", "eyeBigness", e26.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.IS_VOIP)) {
                bundleB.putBoolean(V2TXJSAdapterConstants.IS_VOIP, jSONObject.getBoolean(V2TXJSAdapterConstants.IS_VOIP));
            }
        } catch (JSONException e27) {
            m2.j("MicroMsg.TXLiveParamUtil", "convertLivePusherParams param=%s exp=%s", V2TXJSAdapterConstants.IS_VOIP, e27.getLocalizedMessage());
        }
        return bundleB;
    }
}
