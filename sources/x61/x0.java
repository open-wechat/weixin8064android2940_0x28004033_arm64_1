package x61;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class x0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 534;
    public static final String NAME = "setVolume";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiSetVolume", "invoke JsApiSetVolume!", null);
        if (lVar == null) {
            m2.e("MicroMsg.JsApiSetVolume", "fail:component is null", null);
            return;
        }
        Context context = lVar.getContext();
        if (context == null) {
            m2.e("MicroMsg.JsApiSetVolume", "fail:context is null", null);
            lVar.a(i16, o("fail:context is null"));
            return;
        }
        if (!(context instanceof Activity)) {
            m2.e("MicroMsg.JsApiSetVolume", "fail:context is not Activity", null);
            lVar.a(i16, o("fail:context is not Activity"));
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            m2.e("MicroMsg.JsApiSetVolume", "fail:manager is null", null);
            lVar.a(i16, o("fail:manager is null"));
            return;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int iOptInt = jSONObject.optInt("value", streamVolume);
        m2.j("MicroMsg.JsApiSetVolume", "JsApiSetVolume value:%d, current:%d, max:%d", Integer.valueOf(iOptInt), Integer.valueOf(streamVolume), Integer.valueOf(streamMaxVolume));
        if (iOptInt < 0) {
            streamMaxVolume = 0;
        } else if (iOptInt <= streamMaxVolume) {
            streamMaxVolume = iOptInt;
        }
        if (streamMaxVolume == streamVolume) {
            lVar.a(i16, o("fail:volume does not change"));
        } else {
            sn.a.c(audioManager, 3, streamMaxVolume, 0);
            lVar.a(i16, o("ok"));
        }
    }
}
