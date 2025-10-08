package x61;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.WindowManager;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 232;
    public static final String NAME = "getScreenBrightness";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Context context = lVar.getContext();
        if (context == null) {
            lVar.a(i16, o("fail"));
            m2.e("MicroMsg.JsApiGetScreenBrightness", "context is null, invoke fail!", null);
            return;
        }
        if (!(context instanceof Activity)) {
            lVar.a(i16, o("fail"));
            m2.e("MicroMsg.JsApiGetScreenBrightness", "context is not Activity, invoke fail!", null);
            return;
        }
        WindowManager.LayoutParams attributes = ((Activity) context).getWindow().getAttributes();
        float f16 = attributes.screenBrightness;
        if (f16 < 0.0f) {
            try {
                f16 = Settings.System.getInt(context.getContentResolver(), "screen_brightness") / C();
            } catch (Settings.SettingNotFoundException e16) {
                m2.e("MicroMsg.JsApiGetScreenBrightness", "getSystemBrightnessPercent err %s", e16.getMessage());
                f16 = 0.0f;
                m2.j("MicroMsg.JsApiGetScreenBrightness", "JsApiGetScreenBrightness %f/%f", Float.valueOf(f16), Float.valueOf(attributes.screenBrightness));
                HashMap map = new HashMap();
                map.put("value", Float.valueOf(f16));
                lVar.a(i16, r("ok", map));
            } catch (IllegalArgumentException e17) {
                m2.e("MicroMsg.JsApiGetScreenBrightness", "getSystemBrightnessPercent IllegalArgumentException: %s", e17.getMessage());
                f16 = 0.0f;
                m2.j("MicroMsg.JsApiGetScreenBrightness", "JsApiGetScreenBrightness %f/%f", Float.valueOf(f16), Float.valueOf(attributes.screenBrightness));
                HashMap map2 = new HashMap();
                map2.put("value", Float.valueOf(f16));
                lVar.a(i16, r("ok", map2));
            } catch (Exception e18) {
                m2.e("MicroMsg.JsApiGetScreenBrightness", "getSystemBrightnessPercent err %s", e18.getMessage());
                f16 = 0.0f;
                m2.j("MicroMsg.JsApiGetScreenBrightness", "JsApiGetScreenBrightness %f/%f", Float.valueOf(f16), Float.valueOf(attributes.screenBrightness));
                HashMap map22 = new HashMap();
                map22.put("value", Float.valueOf(f16));
                lVar.a(i16, r("ok", map22));
            }
        }
        m2.j("MicroMsg.JsApiGetScreenBrightness", "JsApiGetScreenBrightness %f/%f", Float.valueOf(f16), Float.valueOf(attributes.screenBrightness));
        HashMap map222 = new HashMap();
        map222.put("value", Float.valueOf(f16));
        lVar.a(i16, r("ok", map222));
    }

    public final int C() {
        try {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("config_screenBrightnessSettingMaximum", "integer", Platform.ANDROID);
            if (identifier != 0) {
                return system.getInteger(identifier);
            }
            return 255;
        } catch (Exception unused) {
            m2.j("MicroMsg.JsApiGetScreenBrightness", "get max brightness fail, fallback to 255", null);
            return 255;
        }
    }
}
