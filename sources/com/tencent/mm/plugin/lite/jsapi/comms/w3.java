package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class w3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException, IOException {
        boolean z17;
        int i16;
        JSONArray jSONArray;
        com.tencent.mm.sdk.platformtools.m2.j("ProcessImage", "invoke processImage.", null);
        try {
            String strOptString = jSONObject.optString("src");
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar = this.f134946e;
            String strQb = ((com.tencent.mm.feature.lite.i) g0Var).Qb(cVar.f335424b, cVar.f335423a, strOptString);
            Bitmap bitmapC = com.tencent.mm.graphics.e.c(strQb);
            if (bitmapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("ProcessImage", "decode image fail. path: %s, data: %s", strQb, jSONObject.toString());
                this.f134946e.b("decode image fail");
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("operations");
            Bitmap bitmapY = null;
            if (jSONArrayOptJSONArray != null) {
                int i17 = 0;
                while (i17 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                    String strOptString2 = jSONObject2.optString("type", "");
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
                    if (!strOptString2.equals("crop") || jSONObjectOptJSONObject == null) {
                        i16 = i17;
                        jSONArray = jSONArrayOptJSONArray;
                        if (!strOptString2.equals("resize") || jSONObjectOptJSONObject == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("ProcessImage", "unknown or invalid operation type. data: %s", jSONObject.toString());
                            this.f134946e.b("unknown or invalid operation type");
                            return;
                        }
                    } else {
                        int iOptInt = jSONObjectOptJSONObject.optInt("x", 0);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("y", 0);
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("width", 0);
                        int iOptInt4 = jSONObjectOptJSONObject.optInt("height", 0);
                        if (iOptInt < 0 || iOptInt2 < 0 || iOptInt3 <= 0 || iOptInt4 <= 0) {
                            i16 = i17;
                            jSONArray = jSONArrayOptJSONArray;
                        } else {
                            i16 = i17;
                            jSONArray = jSONArrayOptJSONArray;
                            bitmapY = y(bitmapC, iOptInt, iOptInt2, iOptInt3, iOptInt4);
                            if (bitmapY == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("ProcessImage", "crop image fail", null);
                                this.f134946e.b("crop image fail");
                                return;
                            }
                        }
                    }
                    i17 = i16 + 1;
                    jSONArrayOptJSONArray = jSONArray;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("output");
            int iOptInt5 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("quality", 100) : 100;
            String str2 = com.tencent.mm.plugin.lite.logic.p2.f() + String.format("%d_%d.jpeg", Long.valueOf(this.f134946e.f335427e), Long.valueOf(System.currentTimeMillis()));
            try {
                OutputStream outputStreamL = w6.L(str2, false);
                bitmapY.compress(Bitmap.CompressFormat.JPEG, iOptInt5, outputStreamL);
                outputStreamL.close();
                z17 = true;
            } catch (IOException unused) {
                z17 = false;
            }
            if (!z17) {
                com.tencent.mm.sdk.platformtools.m2.e("ProcessImage", "save image fail. path: %s", str2);
                this.f134946e.b("save image fail");
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar2 = this.f134946e;
            String str3 = cVar2.f335424b;
            long j16 = cVar2.f335423a;
            ((com.tencent.mm.feature.lite.i) g0Var2).getClass();
            jSONObject3.put(gl.d4.COL_LOCALID, LiteAppCenter.generateLiteAppLocalId(j16, str3, str2));
            com.tencent.mm.sdk.platformtools.m2.j("ProcessImage", "crop image success", null);
            this.f134946e.f(jSONObject3, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("ProcessImage", "process image exception: %s, data: %s", e16.toString(), jSONObject.toString());
            this.f134946e.b("process image json exception");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }

    public Bitmap y(Bitmap bitmap, int i16, int i17, int i18, int i19) {
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            arrayList.add(Integer.valueOf(i18));
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(bitmap);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiProcessImage", com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiProcessImage", com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            return bitmapCreateBitmap;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("ProcessImage", "create bitmap exception. %s", e16.toString());
            return null;
        }
    }
}
