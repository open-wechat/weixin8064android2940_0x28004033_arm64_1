package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Bitmap;
import android.os.Looper;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k4 extends f {
    public static final int CTRL_INDEX = 250;
    public static final String NAME = "captureScreen";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0128 -> B:46:0x016c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x012a -> B:23:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0147 -> B:46:0x016c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0149 -> B:23:0x00d9). Please report as a decompilation issue!!! */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var;
        zc1.e0 e0Var;
        com.tencent.mm.plugin.appbrand.t8 t8Var2 = (com.tencent.mm.plugin.appbrand.t8) lVar;
        String strO = "save bitmap to file failed, . exception : %s";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "captureScreen, appId:%s", t8Var2.getAppId());
        com.tencent.mm.plugin.appbrand.page.g3 g3VarD0 = t8Var2.getRuntime().d0();
        if (g3VarD0 == null || g3VarD0.getPageView() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCaptureScreen", "captureScreen, container or page is null", null);
            t8Var2.a(i16, o("fail:container or page is null"));
            return;
        }
        if (g3VarD0.getPageView() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCaptureScreen", "captureScreen, container or page is null", null);
            t8Var2.a(i16, o("fail:container or page is null"));
            return;
        }
        Bitmap bitmapC = C(t8Var2);
        if (bitmapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCaptureScreen", "bitmap is null, err return", null);
            t8Var2.a(i16, o("fail:can't captureScreen"));
            return;
        }
        zc1.e0 e0Var2 = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.i1 tempDirectory = t8Var2.getFileSystem().getTempDirectory(e0Var2);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
        if (tempDirectory != i1Var) {
            t8Var2.a(i16, o("fail:gen temp file failed"));
            return;
        }
        String strO2 = new com.tencent.mm.vfs.r6((String) e0Var2.f443487a, "appbrand_capture_" + System.currentTimeMillis()).o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "capture bitmap path:%s", strO2);
        try {
            try {
                try {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapC, 100, Bitmap.CompressFormat.PNG, strO2, true);
                    e0Var = new zc1.e0();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCaptureScreen", strO, e16);
                    strO = o("fail:Exception");
                    t8Var2.a(i16, strO);
                    boolean zIsRecycled = bitmapC.isRecycled();
                    t8Var2 = zIsRecycled;
                    if (zIsRecycled == 0) {
                        Object[] objArr = {bitmapC};
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "bitmap recycle %s", objArr);
                        t8Var = objArr;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCaptureScreen", strO, e17);
                strO = o("fail:IOException");
                t8Var2.a(i16, strO);
                boolean zIsRecycled2 = bitmapC.isRecycled();
                t8Var2 = zIsRecycled2;
                if (zIsRecycled2 == 0) {
                    Object[] objArr2 = {bitmapC};
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "bitmap recycle %s", objArr2);
                    t8Var = objArr2;
                }
            }
            if (t8Var2.getFileSystem().createTempFileFrom(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(strO2)), "png", true, e0Var) != i1Var) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCaptureScreen", "create temp file failed, path:%s", strO2);
                t8Var2.a(i16, o("fail:gen temp file failed"));
                boolean zIsRecycled3 = bitmapC.isRecycled();
                t8Var2 = zIsRecycled3;
                if (zIsRecycled3 == 0) {
                    Object[] objArr3 = {bitmapC};
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "bitmap recycle %s", objArr3);
                    t8Var = objArr3;
                    bitmapC.recycle();
                    t8Var2 = t8Var;
                }
            } else {
                HashMap map = new HashMap();
                map.put("tempFilePath", (String) e0Var.f443487a);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "capture bitmap tempFilePath:%s", e0Var.f443487a);
                t8Var2.a(i16, r("ok", map));
                boolean zIsRecycled4 = bitmapC.isRecycled();
                t8Var2 = zIsRecycled4;
                if (zIsRecycled4 == 0) {
                    Object[] objArr4 = {bitmapC};
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "bitmap recycle %s", objArr4);
                    t8Var = objArr4;
                    bitmapC.recycle();
                    t8Var2 = t8Var;
                }
            }
        } catch (Throwable th6) {
            if (!bitmapC.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreen", "bitmap recycle %s", bitmapC);
                bitmapC.recycle();
            }
            throw th6;
        }
    }

    public Bitmap C(com.tencent.mm.plugin.appbrand.t8 t8Var) {
        com.tencent.mm.plugin.appbrand.page.p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 == null) {
            return null;
        }
        return (Bitmap) new j4(this, p5VarL0).a(new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()));
    }
}
