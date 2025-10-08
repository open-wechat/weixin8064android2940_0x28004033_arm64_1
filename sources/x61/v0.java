package x61;

import android.app.Activity;
import android.content.Context;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f420989d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f420990e;

    /* renamed from: f */
    public final /* synthetic */ int f420991f;

    /* renamed from: g */
    public final /* synthetic */ w0 f420992g;

    public v0(w0 w0Var, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f420992g = w0Var;
        this.f420989d = jSONObject;
        this.f420990e = lVar;
        this.f420991f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        float fOptDouble = (float) this.f420989d.optDouble("value");
        w0 w0Var = this.f420992g;
        w0Var.f420995h = fOptDouble;
        Object[] objArr = new Object[2];
        objArr[0] = Float.valueOf(w0Var.f420995h);
        objArr[1] = Float.valueOf(Float.isNaN(w0Var.f420994g) ? -100.0f : w0Var.f420994g);
        m2.j("MicroMsg.JsApiSetScreenBrightness", "set brightness: %f, system brightness: %f", objArr);
        boolean zIsNaN = Float.isNaN(w0Var.f420995h);
        int i16 = this.f420991f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f420990e;
        if (!zIsNaN) {
            float f16 = w0Var.f420995h;
            if ((f16 >= 0.0f || ((int) f16) == -1) && f16 <= 1.0f) {
                Context f139119d = lVar.getF139119d();
                if (f139119d == null) {
                    lVar.a(i16, w0Var.o("fail"));
                    m2.e("MicroMsg.JsApiSetScreenBrightness", "context is null, invoke fail!", null);
                    return;
                }
                if (!(lVar.getF139119d() instanceof Activity)) {
                    m2.e("MicroMsg.JsApiSetScreenBrightness", "setScreenBrightness, server context is not activity, don't do invoke", null);
                    lVar.a(i16, w0Var.o("fail:context is not activity"));
                    return;
                }
                Activity activity = (Activity) f139119d;
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                if (Float.isNaN(w0Var.f420994g)) {
                    w0Var.f420994g = attributes.screenBrightness;
                    com.tencent.mm.plugin.appbrand.x0.a(lVar.getAppId(), new u0(this, attributes, activity));
                }
                float f17 = w0Var.f420995h;
                if (((int) f17) == -1) {
                    attributes.screenBrightness = -1.0f;
                } else {
                    attributes.screenBrightness = Math.max(f17, 0.01f);
                }
                activity.getWindow().setAttributes(attributes);
                lVar.a(i16, w0Var.o("ok"));
                return;
            }
        }
        lVar.a(i16, w0Var.o("fail:value invalid"));
        m2.e("MicroMsg.JsApiSetScreenBrightness", "value invalid", null);
    }
}
