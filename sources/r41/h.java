package r41;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.e0;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f341926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f341927e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f341928f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f341929g;

    public h(i iVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, JSONObject jSONObject) {
        this.f341929g = iVar;
        this.f341926d = lVar;
        this.f341927e = i16;
        this.f341928f = jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws JSONException {
        i iVar;
        c41.n nVar;
        String str;
        String str2;
        int i16;
        i iVar2;
        String str3;
        String str4;
        c41.n nVar2;
        i iVar3;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        String str5;
        c41.n nVar3;
        i iVar4;
        int i28;
        String str6;
        String str7;
        c41.n nVar4;
        i iVar5;
        int i29;
        String str8;
        String str9;
        Bitmap bitmapCreateBitmap;
        String str10 = "MicroMsg.JsApiCanvasToTempFilePath";
        if (!this.f341926d.isRunning()) {
            m2.s("MicroMsg.JsApiCanvasToTempFilePath", "invoke JsApi insertView failed, current page view is null.", null);
            this.f341926d.a(this.f341927e, this.f341929g.o("fail"));
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) this.f341926d.B(c41.k.class)).E(this.f341926d, this.f341928f);
        if (tVarE == null) {
            m2.s("MicroMsg.JsApiCanvasToTempFilePath", "invoke JsApi canvasToTempFilePath failed, component view is null.", null);
            this.f341926d.a(this.f341927e, this.f341929g.o("fail:page is null"));
            return;
        }
        i iVar6 = this.f341929g;
        JSONObject jSONObject = this.f341928f;
        c41.n nVar5 = new c41.n(this.f341926d, this.f341927e);
        iVar6.getClass();
        try {
            int i36 = jSONObject.getInt("canvasId");
            View viewO = ((ba) tVarE.q(jSONObject.optBoolean("independent", false))).o(i36);
            if (viewO == null) {
                m2.s("MicroMsg.JsApiCanvasToTempFilePath", "get view by viewId(%s) return null.", Integer.valueOf(i36));
                nVar5.a(iVar6.o("fail:get canvas by canvasId failed"));
                return;
            }
            if (!(viewO instanceof CoverViewContainer)) {
                m2.s("MicroMsg.JsApiCanvasToTempFilePath", "the view(%s) is not a instance of CoverViewContainer.", Integer.valueOf(i36));
                nVar5.a(iVar6.o("fail:the view is not a instance of CoverViewContainer"));
                return;
            }
            View view = (View) ((CoverViewContainer) viewO).d(View.class);
            if (view == 0) {
                m2.s("MicroMsg.JsApiCanvasToTempFilePath", "getTargetView return null, viewId(%s).", Integer.valueOf(i36));
                nVar5.a(iVar6.o("fail:target view is null."));
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            try {
                try {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(config);
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(measuredHeight));
                    arrayList.add(Integer.valueOf(measuredWidth));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasToTempFilePath", "toTempFilePath", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentView;Lorg/json/JSONObject;Lcom/tencent/mm/plugin/appbrand/jsapi/base/JsApiCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    try {
                        try {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                            ie0.a.e(obj, bitmapCreateBitmap2, "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasToTempFilePath", "toTempFilePath", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentView;Lorg/json/JSONObject;Lcom/tencent/mm/plugin/appbrand/jsapi/base/JsApiCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                            float fH = zc1.z.h(jSONObject, "x", 0.0f);
                            float fH2 = zc1.z.h(jSONObject, "y", 0.0f);
                            float f16 = measuredWidth;
                            float fH3 = zc1.z.h(jSONObject, "width", f16);
                            float f17 = measuredHeight;
                            float fH4 = zc1.z.h(jSONObject, "height", f17);
                            if (fH + fH3 > f16) {
                                fH3 = f16 - fH;
                            }
                            if (fH2 + fH4 > f17) {
                                fH4 = f17 - fH2;
                            }
                            float fK = x8.K(jSONObject.optString("destWidth"), fH3);
                            float fK2 = x8.K(jSONObject.optString("destHeight"), fH4);
                            int i37 = (int) fH;
                            if (i37 < 0 || (i18 = (int) fH2) < 0 || (i19 = (int) fH3) <= 0) {
                                nVar2 = nVar5;
                                iVar3 = iVar6;
                                i17 = i36;
                            } else {
                                int i38 = (int) fH4;
                                if (i38 > 0 && ((int) (fH + fH3)) <= measuredWidth && ((int) (fH2 + fH4)) <= measuredHeight && (i26 = (int) fK) > 0 && (i27 = (int) fK2) > 0) {
                                    if (view instanceof e21.b) {
                                        ((e21.b) view).d(new w11.l(bitmapCreateBitmap2));
                                    } else {
                                        view.draw(new w11.l(bitmapCreateBitmap2));
                                    }
                                    if (fH3 == f16 && fH4 == f17) {
                                        str7 = "MicroMsg.JsApiCanvasToTempFilePath";
                                    } else {
                                        try {
                                            je0.a aVar = new je0.a();
                                            aVar.c(Boolean.FALSE);
                                            aVar.c(null);
                                            aVar.c(Integer.valueOf(i38));
                                            aVar.c(Integer.valueOf(i19));
                                            aVar.c(Integer.valueOf(i18));
                                            aVar.c(Integer.valueOf(i37));
                                            aVar.c(bitmapCreateBitmap2);
                                            Object obj2 = new Object();
                                            ie0.a.d(obj2, aVar.b(), "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasToTempFilePath", "toTempFilePath", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentView;Lorg/json/JSONObject;Lcom/tencent/mm/plugin/appbrand/jsapi/base/JsApiCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                                            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                                            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/canvas/JsApiCanvasToTempFilePath", "toTempFilePath", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentView;Lorg/json/JSONObject;Lcom/tencent/mm/plugin/appbrand/jsapi/base/JsApiCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                                            str7 = "MicroMsg.JsApiCanvasToTempFilePath";
                                        } catch (Exception e16) {
                                            e = e16;
                                            nVar4 = nVar5;
                                            iVar5 = iVar6;
                                            i29 = i36;
                                            str8 = "create bitmap failed, viewId(%s). Exception : %s";
                                            str9 = "fail:create bitmap failed";
                                            str7 = "MicroMsg.JsApiCanvasToTempFilePath";
                                        } catch (Throwable th6) {
                                            th = th6;
                                            str5 = "create bitmap failed, viewId(%s). Throwable : %s";
                                            nVar3 = nVar5;
                                            iVar4 = iVar6;
                                            i28 = i36;
                                            str6 = "fail:create bitmap failed";
                                            str7 = "MicroMsg.JsApiCanvasToTempFilePath";
                                        }
                                        try {
                                            m2.j(str7, "bitmap recycle %s", bitmapCreateBitmap2);
                                            bitmapCreateBitmap2.recycle();
                                            bitmapCreateBitmap2 = bitmapCreateBitmap;
                                        } catch (Exception e17) {
                                            e = e17;
                                            nVar4 = nVar5;
                                            iVar5 = iVar6;
                                            i29 = i36;
                                            str8 = "create bitmap failed, viewId(%s). Exception : %s";
                                            str9 = "fail:create bitmap failed";
                                            m2.s(str7, str8, Integer.valueOf(i29), e);
                                            nVar4.a(iVar5.o(str9));
                                            return;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str5 = "create bitmap failed, viewId(%s). Throwable : %s";
                                            nVar3 = nVar5;
                                            iVar4 = iVar6;
                                            i28 = i36;
                                            str6 = "fail:create bitmap failed";
                                            m2.s(str7, str5, Integer.valueOf(i28), th);
                                            nVar3.a(iVar4.o(str6));
                                            return;
                                        }
                                    }
                                    if (fH3 != fK || fH4 != fK2) {
                                        try {
                                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap2, i26, i27, false);
                                            m2.j(str7, "bitmap recycle %s", bitmapCreateBitmap2);
                                            bitmapCreateBitmap2.recycle();
                                            bitmapCreateBitmap2 = bitmapCreateScaledBitmap;
                                        } catch (Exception e18) {
                                            m2.s(str7, "create bitmap failed, viewId(%s). Exception : %s", Integer.valueOf(i36), e18);
                                            nVar5.a(iVar6.o("fail:create bitmap failed"));
                                            return;
                                        } catch (Throwable th8) {
                                            m2.s(str7, "create bitmap failed, viewId(%s). Throwable : %s", Integer.valueOf(i36), th8);
                                            nVar5.a(iVar6.o("fail:create bitmap failed"));
                                            return;
                                        }
                                    }
                                    Bitmap.CompressFormat compressFormatC = i.C(jSONObject);
                                    String str11 = compressFormatC == Bitmap.CompressFormat.JPEG ? "jpg" : "png";
                                    r6 r6VarAllocTempFile = tVarE.getFileSystem().allocTempFile("canvas_" + i36 + "." + str11);
                                    if (r6VarAllocTempFile == null) {
                                        m2.e(str7, "toTempFilePath, alloc file failed", null);
                                        nVar5.a(iVar6.o("fail alloc file failed"));
                                        return;
                                    }
                                    String strO = r6VarAllocTempFile.o();
                                    try {
                                        com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap2, i.D(jSONObject), compressFormatC, strO, true);
                                        e0 e0Var = new e0();
                                        tVarE.getFileSystem().createTempFileFrom(new r6(z7.a(strO)), str11, true, e0Var);
                                        String str12 = (String) e0Var.f443487a;
                                        HashMap map = new HashMap();
                                        map.put("tempFilePath", str12);
                                        nVar5.a(iVar6.r("ok", map));
                                        return;
                                    } catch (IOException e19) {
                                        m2.s(str7, "save bitmap to file failed, viewId(%s). exception : %s", Integer.valueOf(i36), e19);
                                        nVar5.a(iVar6.o("fail:write file failed"));
                                        return;
                                    } catch (Throwable th9) {
                                        m2.s(str7, "save bitmap to file failed, viewId(%s). throwable : %s", Integer.valueOf(i36), th9);
                                        nVar5.a(iVar6.o("fail:write file failed"));
                                        return;
                                    }
                                }
                                nVar2 = nVar5;
                                iVar3 = iVar6;
                                i17 = i36;
                                str10 = "MicroMsg.JsApiCanvasToTempFilePath";
                            }
                            m2.e(str10, "illegal arguments(x : %s, y : %s, width : %s, height : %s) failed, viewId(%s).", Float.valueOf(fH), Float.valueOf(fH2), Float.valueOf(fH3), Float.valueOf(fH4), Integer.valueOf(i17));
                            nVar2.a(iVar3.o("fail:illegal arguments"));
                        } catch (Exception e26) {
                            e = e26;
                            iVar = iVar6;
                            nVar = nVar5;
                            i16 = i36;
                            str = "create bitmap failed, viewId(%s). Exception : %s";
                            str2 = "fail:create bitmap failed";
                            m2.s("MicroMsg.JsApiCanvasToTempFilePath", str, Integer.valueOf(i16), e);
                            nVar.a(iVar.o(str2));
                        } catch (Throwable th10) {
                            th = th10;
                            iVar2 = iVar6;
                            str3 = "create bitmap failed, viewId(%s). Throwable : %s";
                            str4 = "fail:create bitmap failed";
                            m2.s("MicroMsg.JsApiCanvasToTempFilePath", str3, Integer.valueOf(i36), th);
                            nVar5.a(iVar2.o(str4));
                        }
                    } catch (Exception e27) {
                        e = e27;
                        iVar = iVar6;
                        nVar = nVar5;
                        str2 = "fail:create bitmap failed";
                        i16 = i36;
                        str = "create bitmap failed, viewId(%s). Exception : %s";
                    }
                } catch (Exception e28) {
                    e = e28;
                    iVar = iVar6;
                    nVar = nVar5;
                    str = "create bitmap failed, viewId(%s). Exception : %s";
                    str2 = "fail:create bitmap failed";
                    i16 = i36;
                }
            } catch (Throwable th11) {
                th = th11;
                iVar2 = iVar6;
                str3 = "create bitmap failed, viewId(%s). Throwable : %s";
                str4 = "fail:create bitmap failed";
            }
        } catch (JSONException e29) {
            m2.s("MicroMsg.JsApiCanvasToTempFilePath", "canvasId do not exist. exception : %s", e29);
            nVar5.a(iVar6.o("fail:canvasId do not exist"));
        }
    }
}
