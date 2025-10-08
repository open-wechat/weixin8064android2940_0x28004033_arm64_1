package x61;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 535;
    public static final String NAME = "getVolume";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiGetVolume", "invoke JsApiGetVolume!", null);
        if (lVar == null) {
            m2.e("MicroMsg.JsApiGetVolume", "component is null", null);
            return;
        }
        Context context = lVar.getContext();
        if (context == null) {
            m2.e("MicroMsg.JsApiGetVolume", "fail:context is null", null);
            lVar.a(i16, o("fail:context is null"));
            return;
        }
        if (!(context instanceof Activity)) {
            m2.e("MicroMsg.JsApiGetVolume", "fail:context is not Activity", null);
            lVar.a(i16, o("fail:context is not Activity"));
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            m2.e("MicroMsg.JsApiGetVolume", "fail:manager is null", null);
            lVar.a(i16, o("fail:manager is null"));
            return;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        m2.j("MicroMsg.JsApiGetVolume", "JsApiGetVolume %d/%d", Integer.valueOf(streamVolume), Integer.valueOf(streamMaxVolume));
        HashMap map = new HashMap();
        map.put("currentVolume", Integer.valueOf(streamVolume));
        map.put("maxVolume", Integer.valueOf(streamMaxVolume));
        lVar.a(i16, r("ok", map));
    }
}
