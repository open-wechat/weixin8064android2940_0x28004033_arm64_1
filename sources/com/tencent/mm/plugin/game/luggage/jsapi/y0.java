package com.tencent.mm.plugin.game.luggage.jsapi;

import android.graphics.Bitmap;
import android.util.Base64;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f131358d;

    /* renamed from: e */
    public final /* synthetic */ int f131359e;

    /* renamed from: f */
    public final /* synthetic */ boolean f131360f;

    /* renamed from: g */
    public final /* synthetic */ String f131361g;

    /* renamed from: h */
    public final /* synthetic */ JSONObject f131362h;

    /* renamed from: i */
    public final /* synthetic */ zc.b f131363i;

    public y0(a1 a1Var, Bitmap bitmap, int i16, boolean z16, String str, JSONObject jSONObject, zc.b bVar) {
        this.f131358d = bitmap;
        this.f131359e = i16;
        this.f131360f = z16;
        this.f131361g = str;
        this.f131362h = jSONObject;
        this.f131363i = bVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        zc.b bVar = this.f131363i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap bitmap = this.f131358d;
        int i16 = this.f131359e;
        bitmap.compress(compressFormat, i16, byteArrayOutputStream);
        String str = "data:image/jpg;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        boolean z16 = this.f131360f;
        JSONObject jSONObject = this.f131362h;
        if (!z16) {
            String str2 = x3.g("bundle", null) + this.f131361g;
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, i16, Bitmap.CompressFormat.JPEG, str2, true);
                IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCString(str2), z0.class);
                jSONObject.put(gl.d4.COL_LOCALID, iPCString != null ? iPCString.f64406d : "");
            } catch (IOException | JSONException unused) {
            }
        }
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        try {
            bVar.e(jSONObject.put("imgData", str));
        } catch (JSONException unused2) {
            bVar.c("fail", null);
        }
    }
}
