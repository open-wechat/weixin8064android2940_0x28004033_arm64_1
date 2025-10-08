package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.jsapi.media.n6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class x3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {

    /* renamed from: e */
    public static String f131354e = "";

    public static boolean f(String str, InputStream inputStream) {
        OutputStream outputStreamI = null;
        try {
            try {
                r6 r6Var = new r6(z7.a(str));
                r6 r6VarR = r6Var.r();
                Objects.requireNonNull(r6VarR);
                r6VarR.H();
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
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveImageToPhotosAlbum", "writeFile exp %s", e16);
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

    public static String g(String str, String str2) {
        if (x8.K0(str)) {
            str = !x8.K0(str2) ? str2 : "_";
        }
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir() + "/gamecenter/tmp/" + str + "/";
    }

    public static void h(Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str + str2, true);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveImageToPhotosAlbum", "save temp file failed", null);
        }
    }

    public static void i(String str, String str2, Bitmap bitmap, Context context, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        ((rd5.t0) rd5.t0.f344539d).g(new c4(bitmap, str, q5Var, context, str2));
    }

    @Override // zc.c
    public String b() {
        return n6.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSaveImageToPhotosAlbum", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            bVar.c("invalid_params", null);
            return;
        }
        String strOptString = jSONObject.optString(gl.d4.COL_LOCALID);
        String strOptString2 = jSONObject.optString("imgUrl");
        String strOptString3 = jSONObject.optString("base64ImgStr");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tailInfo");
        f131354e = g("bundle", null);
        final y3 y3Var = new y3(this, bVar, jSONObjectOptJSONObject);
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443406d, new a4(this, strOptString3, bVar, y3Var, strOptString2, strOptString), new Runnable() { // from class: com.tencent.mm.plugin.game.luggage.jsapi.x3$$a
            @Override // java.lang.Runnable
            public final void run() {
                y3Var.a("saveToPhotosAlbum fail:system permission denied", null);
            }
        });
    }
}
