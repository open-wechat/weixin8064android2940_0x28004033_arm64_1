package com.tencent.mm.plugin.webview.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class WebViewJSSDKImageItem extends WebViewJSSDKFileItem {
    public static final Parcelable.Creator<WebViewJSSDKImageItem> CREATOR = new i4();

    /* renamed from: w, reason: collision with root package name */
    public boolean f172719w;

    public WebViewJSSDKImageItem() {
        this.f172710n = 1;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        try {
            jSONObjectA.put("isGif", this.f172719w);
        } catch (JSONException unused) {
        }
        return jSONObjectA;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String b() {
        return "jpeg";
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String c() {
        return "image";
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public void d(JSONObject jSONObject) throws JSONException {
        super.d(jSONObject);
        if (jSONObject != null) {
            this.f172719w = jSONObject.optBoolean("isGif");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void f() throws Throwable {
        z7 z7VarA = z7.a(this.f172706g);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewJSSDkImageItem", "Original file not existed", null);
            return;
        }
        String str2 = this.f172705f;
        if (str2 == null) {
            yb0.m3 m3Var = (yb0.m3) bv4.n0.c(yb0.m3.class);
            String str3 = System.currentTimeMillis() + "";
            ((xb0.h4) m3Var).getClass();
            this.f172705f = j5.c(str3);
        } else if (str2.equals(this.f172706g)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewJSSDkImageItem", "Thumb file is original file", null);
            return;
        }
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(this.f172706g, 640, 640, false);
        if (bitmapO != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewJSSDkImageItem", "extract thumbnail bitmap", null);
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, com.tencent.mm.sdk.platformtools.l.a(this.f172706g));
            if (bitmapS0 != null) {
                try {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 100, Bitmap.CompressFormat.JPEG, this.f172705f, true);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDkImageItem", "save bitmap to file failed : %s", e16.getMessage());
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewJSSDkImageItem", "Thumb Path: %s", this.f172705f);
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f172719w ? 1 : 0);
    }

    public WebViewJSSDKImageItem(Parcel parcel) {
        super(parcel);
        this.f172719w = parcel.readInt() == 1;
    }
}
