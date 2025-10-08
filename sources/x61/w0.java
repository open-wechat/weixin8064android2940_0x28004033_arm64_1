package x61;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 229;
    public static final String NAME = "setScreenBrightness";

    /* renamed from: g, reason: collision with root package name */
    public float f420994g = Float.NaN;

    /* renamed from: h, reason: collision with root package name */
    public float f420995h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiSetScreenBrightness", "data is null", null);
        } else if (lVar.getContext() instanceof Activity) {
            x3.h(new v0(this, jSONObject, lVar, i16));
        } else {
            m2.e("MicroMsg.JsApiSetScreenBrightness", "setScreenBrightness, server context is not activity, don't do invoke", null);
            lVar.a(i16, o("fail:context is not activity"));
        }
    }
}
