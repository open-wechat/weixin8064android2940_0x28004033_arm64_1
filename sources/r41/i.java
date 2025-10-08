package r41;

import android.graphics.Bitmap;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes6.dex */
public class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 100;
    public static final String NAME = "canvasToTempFilePath";

    public static Bitmap.CompressFormat C(JSONObject jSONObject) {
        return "jpg".equalsIgnoreCase(jSONObject.optString("fileType")) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    public static int D(JSONObject jSONObject) {
        float fOptDouble = (float) jSONObject.optDouble("quality", 1.0d);
        return (int) (fOptDouble >= 0.0f ? fOptDouble > 1.0f ? 100.0f : fOptDouble * 100.0f : 0.0f);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        k0.a().postToWorker(new h(this, lVar, i16, jSONObject));
    }
}
