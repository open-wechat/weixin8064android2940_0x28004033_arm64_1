package x61;

import android.os.Vibrator;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 231;
    public static final String NAME = "vibrateLong";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar.getAppState() != r11.b.FOREGROUND) {
            lVar.a(i16, o("fail:not allowed in background"));
            return;
        }
        Vibrator vibrator = (Vibrator) lVar.getContext().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(400L);
        }
        lVar.a(i16, o("ok"));
    }
}
