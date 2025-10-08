package r41;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 372;
    public static final String NAME = "canvasGetImageData";

    public static Map C(int[] iArr, int i16, int i17) {
        byte[] bArr = new byte[iArr.length * 4];
        int i18 = 0;
        for (int i19 : iArr) {
            int i26 = i18 + 1;
            bArr[i18] = (byte) ((i19 >> 16) & 255);
            int i27 = i26 + 1;
            bArr[i26] = (byte) ((i19 >> 8) & 255);
            int i28 = i27 + 1;
            bArr[i27] = (byte) (i19 & 255);
            i18 = i28 + 1;
            bArr[i28] = (byte) ((i19 >> 24) & 255);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        HashMap map = new HashMap();
        map.put("data", byteBufferWrap);
        map.put("width", Integer.valueOf(i16));
        map.put("height", Integer.valueOf(i17));
        return map;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int i17;
        int i18;
        View view;
        int i19;
        int i26;
        int i27 = i16;
        try {
            int i28 = jSONObject.getInt("canvasId");
            com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject);
            if (tVarE == null) {
                m2.s("MicroMsg.JsApiCanvasGetImageData", "invoke JsApi canvasGetImageData failed, component view is null.", null);
                lVar.a(i27, o("fail:page is null"));
                return;
            }
            View viewO = ((ba) tVarE.q(jSONObject.optBoolean("independent", false))).o(i28);
            if (viewO == null) {
                m2.s("MicroMsg.JsApiCanvasGetImageData", "view(%s) is null.", Integer.valueOf(i28));
                lVar.a(i27, o("fail:view is null"));
                return;
            }
            if (!(viewO instanceof CoverViewContainer)) {
                m2.s("MicroMsg.JsApiCanvasGetImageData", "the viewId is not a canvas(%s).", Integer.valueOf(i28));
                lVar.a(i27, o("fail:illegal view type"));
                return;
            }
            View view2 = (View) ((CoverViewContainer) viewO).d(View.class);
            if (!(view2 instanceof e21.b)) {
                m2.j("MicroMsg.JsApiCanvasGetImageData", "the view is not a instance of CanvasView.(%s)", Integer.valueOf(i28));
                lVar.a(i27, o("fail:illegal view type"));
                return;
            }
            float f16 = zc1.z.f();
            int iOptInt = jSONObject.optInt("x");
            int iOptInt2 = jSONObject.optInt("y");
            int iOptInt3 = jSONObject.optInt("width");
            int iOptInt4 = jSONObject.optInt("height");
            if (iOptInt3 == 0 || iOptInt4 == 0) {
                m2.j("MicroMsg.JsApiCanvasGetImageData", "width(%s) or height(%s) is 0.(%s)", Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt4), Integer.valueOf(i28));
                lVar.a(i27, o("fail:width or height is 0"));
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
            int iRound = Math.round(iOptInt * f16);
            int iRound2 = Math.round(iOptInt2 * f16);
            int iRound3 = Math.round(iOptInt3 * f16);
            int iRound4 = Math.round(iOptInt4 * f16);
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = view2.getMeasuredHeight();
            if (iRound < 0) {
                i17 = iOptInt;
                i18 = 0;
            } else if (iRound >= measuredWidth) {
                lVar.a(i27, x(lVar, "ok", C(new int[iOptInt3 * iOptInt4], iOptInt3, iOptInt4)));
                return;
            } else {
                i17 = iOptInt;
                i18 = iRound;
            }
            if (iRound2 < 0) {
                view = view2;
                i19 = iOptInt2;
                i26 = 0;
            } else if (iRound2 >= measuredHeight) {
                lVar.a(i27, x(lVar, "ok", C(new int[iOptInt3 * iOptInt4], iOptInt3, iOptInt4)));
                return;
            } else {
                view = view2;
                i19 = iOptInt2;
                i26 = iRound2;
            }
            int i29 = iRound + iRound3;
            if (i29 > measuredWidth) {
                iRound3 = measuredWidth - i18;
            } else if (i29 <= 0) {
                lVar.a(i27, x(lVar, "ok", C(new int[iOptInt3 * iOptInt4], iOptInt3, iOptInt4)));
                return;
            } else if (iRound < 0) {
                iRound3 = i29;
            }
            int i36 = iRound2 + iRound4;
            if (i36 > measuredHeight) {
                iRound4 = measuredHeight - i26;
            } else if (i36 <= 0) {
                lVar.a(i27, x(lVar, "ok", C(new int[iOptInt3 * iOptInt4], iOptInt3, iOptInt4)));
                return;
            } else if (iRound2 < 0) {
                iRound4 = i36;
            }
            int iRound5 = Math.round(i18 / f16);
            int iRound6 = Math.round(i26 / f16);
            int iRound7 = Math.round(iRound3 / f16);
            int iRound8 = Math.round(iRound4 / f16);
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iRound4));
                arrayList.add(Integer.valueOf(iRound3));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasGetImageData", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasGetImageData", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    w11.l lVar2 = new w11.l(bitmapCreateBitmap);
                    lVar2.save();
                    lVar2.translate(-i18, -i26);
                    ((e21.b) view).d(lVar2);
                    lVar2.restore();
                    int[] iArr = new int[iOptInt3 * iOptInt4];
                    try {
                        Bitmap.createScaledBitmap(bitmapCreateBitmap, iRound7, iRound8, false).getPixels(iArr, ((iRound6 - i19) * iOptInt3) + (iRound5 - i17), iOptInt3, 0, 0, iRound7, iRound8);
                        lVar.a(i16, x(lVar, "ok", C(iArr, iOptInt3, iOptInt4)));
                    } catch (Exception e16) {
                        m2.s("MicroMsg.JsApiCanvasGetImageData", "getPixels failed, viewId(%s). Exception: %s", Integer.valueOf(i28), e16);
                        m2.s("MicroMsg.JsApiCanvasGetImageData", "getPixels failed. finalXDp:%d finalYDp:%d finalWidthDp:%d finalHeightDp:%d wDp:%d data:%s", Integer.valueOf(iRound5), Integer.valueOf(iRound6), Integer.valueOf(iRound7), Integer.valueOf(iRound8), Integer.valueOf(iOptInt3), jSONObject);
                        lVar.a(i16, o("fail: getPixels failed"));
                    }
                } catch (Exception e17) {
                    e = e17;
                    i27 = i16;
                    m2.s("MicroMsg.JsApiCanvasGetImageData", "create bitmap failed, viewId(%s). Exception : %s", Integer.valueOf(i28), e);
                    lVar.a(i27, o("fail:create bitmap failed"));
                }
            } catch (Exception e18) {
                e = e18;
            }
        } catch (JSONException e19) {
            m2.j("MicroMsg.JsApiCanvasGetImageData", "get canvas id failed, %s", Log.getStackTraceString(e19));
            lVar.a(i27, o("fail:illegal canvasId"));
        }
    }
}
