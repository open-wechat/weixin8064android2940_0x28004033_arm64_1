package r41;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 373;
    public static final String NAME = "canvasPutImageData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str = "MicroMsg.JsApiCanvasPutImageData";
        try {
            int i17 = jSONObject.getInt("canvasId");
            com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject);
            if (tVarE == null) {
                m2.s("MicroMsg.JsApiCanvasPutImageData", "invoke JsApi canvasPutImageData failed, component view is null.", null);
                lVar.a(i16, o("fail:page is null"));
                return;
            }
            View viewO = ((ba) tVarE.q(jSONObject.optBoolean("independent", false))).o(i17);
            if (viewO == null) {
                m2.s("MicroMsg.JsApiCanvasPutImageData", "view(%s) is null.", Integer.valueOf(i17));
                lVar.a(i16, o("fail:view is null"));
                return;
            }
            if (!(viewO instanceof CoverViewContainer)) {
                m2.s("MicroMsg.JsApiCanvasPutImageData", "the viewId is not a canvas(%s).", Integer.valueOf(i17));
                lVar.a(i16, o("fail:illegal view type"));
                return;
            }
            KeyEvent.Callback callback = (View) ((CoverViewContainer) viewO).d(View.class);
            if (!(callback instanceof e21.b)) {
                m2.j("MicroMsg.JsApiCanvasPutImageData", "the view is not a instance of CanvasView.(%s)", Integer.valueOf(i17));
                lVar.a(i16, o("fail:illegal view type"));
                return;
            }
            float f16 = zc1.z.f();
            int iOptInt = jSONObject.optInt("x");
            int iOptInt2 = jSONObject.optInt("y");
            int iOptInt3 = jSONObject.optInt("width");
            int iOptInt4 = jSONObject.optInt("height");
            Math.round(iOptInt * f16);
            Math.round(iOptInt2 * f16);
            Math.round(iOptInt3 * f16);
            Math.round(iOptInt4 * f16);
            if (iOptInt3 == 0 || iOptInt4 == 0) {
                m2.j("MicroMsg.JsApiCanvasPutImageData", "width(%s) or height(%s) is 0.(%s)", Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt4), Integer.valueOf(i17));
                lVar.a(i16, o("fail:width or height is 0"));
                return;
            }
            if (iOptInt3 < 0) {
                iOptInt += iOptInt3;
                iOptInt3 = -iOptInt3;
            }
            if (iOptInt4 < 0) {
                iOptInt2 += iOptInt4;
                iOptInt4 = -iOptInt4;
            }
            try {
                Object obj = jSONObject.get("data");
                if (!(obj instanceof ByteBuffer)) {
                    m2.j("MicroMsg.JsApiCanvasPutImageData", "get data failed, value is not a ByteBuffer", null);
                    lVar.a(i16, o("fail:illegal data"));
                    return;
                }
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                JSONArray jSONArray = new JSONArray();
                byte[] bArrA = zc1.h.a(byteBuffer);
                int length = bArrA.length / 4;
                int[] iArr = new int[length];
                int i18 = 0;
                int i19 = 0;
                while (i18 < length) {
                    int i26 = i19 + 1;
                    int i27 = (bArrA[i19] & 255) << 16;
                    int i28 = i26 + 1;
                    int i29 = length;
                    int i36 = ((bArrA[i26] & 255) << 8) | i27;
                    int i37 = i28 + 1;
                    String str2 = str;
                    int i38 = (bArrA[i28] & 255) | i36;
                    i19 = i37 + 1;
                    iArr[i18] = i38 | ((bArrA[i37] & 255) << 24);
                    i18++;
                    length = i29;
                    str = str2;
                }
                String str3 = str;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(iOptInt);
                    jSONArray2.put(iOptInt2);
                    jSONArray2.put(iOptInt3);
                    jSONArray2.put(iOptInt4);
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(config);
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(iOptInt4));
                    arrayList.add(Integer.valueOf(iOptInt3));
                    arrayList.add(iArr);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasPutImageData", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), (Bitmap.Config) arrayList.get(3));
                    ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasPutImageData", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    jSONArray2.put(bitmapCreateBitmap);
                    jSONObject2.put(oa.b.METHOD, "__setPixels");
                    jSONObject2.put("data", jSONArray2);
                    jSONArray.put(jSONObject2);
                    e21.b bVar = (e21.b) callback;
                    bVar.a(jSONArray, new f(this, lVar, i16));
                    bVar.b();
                } catch (JSONException e16) {
                    m2.s(str3, "put json value error : %s", e16);
                    lVar.a(i16, o("fail:build action JSON error"));
                }
            } catch (JSONException e17) {
                m2.j("MicroMsg.JsApiCanvasPutImageData", "get data failed, %s", Log.getStackTraceString(e17));
                lVar.a(i16, o("fail:missing data"));
            }
        } catch (JSONException e18) {
            m2.j("MicroMsg.JsApiCanvasPutImageData", "get canvas id failed, %s", Log.getStackTraceString(e18));
            lVar.a(i16, o("fail:illegal canvasId"));
        }
    }
}
