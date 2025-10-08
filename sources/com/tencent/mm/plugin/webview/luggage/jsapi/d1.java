package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.graphics.Bitmap;
import android.util.Base64;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class d1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172264d;

    public d1(f1 f1Var, zc.b bVar) {
        this.f172264d = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        Bitmap bitmapF;
        IPCString iPCString = (IPCString) obj;
        zc.b bVar = this.f172264d;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetLocalImgData", "path is null", null);
            bVar.c("fail", null);
            return;
        }
        try {
            String str = iPCString.f64406d;
            if (str != null && (bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null)) != null && !bitmapF.isRecycled()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapF.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                String strEncodeToString = Base64.encodeToString(byteArray, 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLocalImgData", "rawData lenght = %d, base64 lenght = %d", Integer.valueOf(byteArray.length), Integer.valueOf(strEncodeToString.length()));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("localData", strEncodeToString);
                bVar.e(jSONObject);
                bitmapF.recycle();
                return;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetLocalImgData", e16.getMessage(), null);
        }
        bVar.c("fail", null);
    }
}
