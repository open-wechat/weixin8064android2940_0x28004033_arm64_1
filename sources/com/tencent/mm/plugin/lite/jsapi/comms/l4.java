package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l4 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g */
    public String f135107g = "";

    public static void y(l4 l4Var, String str, JSONObject jSONObject) {
        l4Var.getClass();
        if (jSONObject == null) {
            return;
        }
        SourceImgInfo sourceImgInfo = new SourceImgInfo(jSONObject.optString("url", ""), 1);
        ((com.tencent.mm.modelimage.z1) ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).ma()).getClass();
        sourceImgInfo.toString();
        com.tencent.mm.modelimage.z1.f67107a.z(str, sourceImgInfo);
    }

    public static boolean z(l4 l4Var, String str, InputStream inputStream) {
        l4Var.getClass();
        OutputStream outputStreamI = null;
        try {
            try {
                r6 r6Var = new r6(z7.a(str));
                r6Var.r().H();
                outputStreamI = w6.I(r6Var);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = inputStream.read(bArr, 0, 4096);
                    if (i16 == -1) {
                        outputStreamI.flush();
                        x8.v1(outputStreamI);
                        x8.v1(inputStream);
                        return true;
                    }
                    outputStreamI.write(bArr, 0, i16);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSaveToPhotosAlbum", "writeFile exp %s", e16);
                x8.v1(outputStreamI);
                x8.v1(inputStream);
                return false;
            }
        } catch (Throwable th6) {
            x8.v1(outputStreamI);
            x8.v1(inputStream);
            throw th6;
        }
    }

    public boolean A(String str) {
        return ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Rb(str).equals("video");
    }

    public String B(String str, boolean z16, boolean z17) {
        if (z16) {
            if (TextUtils.isEmpty(str)) {
                str = "jpg";
            }
            return mt4.c.a(str);
        }
        if (!z17) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            str = "mp4";
        }
        return mt4.c.b(str);
    }

    public String C(String str) {
        return str.isEmpty() ? "" : ((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).aa(str).f172704e;
    }

    public void D(String str, String str2, Bitmap bitmap, JSONObject jSONObject) {
        j4 j4Var = new j4(this, str2, str, bitmap, jSONObject);
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(c(), j4Var, new k4(this));
    }

    public void E(String str, boolean z16, boolean z17) {
        if (z16) {
            co.a.makeText(c(), c().getString(R.string.lkm, mt4.c.e()), 1).show();
        } else if (z17) {
            co.a.makeText(c(), c().getString(R.string.lkn, mt4.c.c(str)), 1).show();
        }
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strC;
        if (jSONObject == null) {
            this.f134947f.a("param is null");
            return;
        }
        this.f135107g = com.tencent.mm.plugin.lite.logic.p2.e(str, "bundle", null);
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        String strOptString2 = jSONObject.optString(gl.d4.COL_LOCALID);
        String strOptString3 = jSONObject.optString("base64ImgStr");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tailInfo");
        if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2) && TextUtils.isEmpty(strOptString3)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSaveToPhotosAlbum", "saveToPhotosAlbum fail, filePath is null", null);
            this.f134947f.a("saveToPhotosAlbum fail, filePath is null");
            return;
        }
        if (x8.K0(strOptString3)) {
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString2);
                strC = C(strOptString);
            } else if (TextUtils.isEmpty(strOptString2) && ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strOptString)) {
                strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString);
                strC = C(strOptString);
            } else {
                if (!w6.k(strOptString)) {
                    if (x8.K0(strOptString) || !strOptString.startsWith("http")) {
                        this.f134947f.a("saveToPhotosAlbum fail, file not found");
                        return;
                    }
                    ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(strOptString, new g4(this, strOptString, strOptString2, jSONObjectOptJSONObject, str));
                    return;
                }
                strC = C(strOptString);
            }
            D(strOptString, strC, null, jSONObjectOptJSONObject);
            return;
        }
        int iIndexOf = strOptString3.indexOf(";base64,");
        if (iIndexOf != -1) {
            strOptString3 = strOptString3.substring(iIndexOf + 8);
        }
        try {
            byte[] bArrDecode = Base64.decode(strOptString3, 2);
            int length = bArrDecode.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArrDecode);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSaveToPhotosAlbum", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSaveToPhotosAlbum", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            if (bitmapDecodeByteArray == null) {
                this.f134947f.a("error base64");
            } else {
                D("", "", bitmapDecodeByteArray, jSONObjectOptJSONObject);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSaveToPhotosAlbum", "error base64, decode failed %s", e16.getMessage());
            this.f134947f.a("error base64");
        }
    }
}
