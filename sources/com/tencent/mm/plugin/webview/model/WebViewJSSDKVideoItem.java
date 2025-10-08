package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class WebViewJSSDKVideoItem extends WebViewJSSDKFileItem {
    public static final Parcelable.Creator<WebViewJSSDKVideoItem> CREATOR = new k4();

    /* renamed from: w, reason: collision with root package name */
    public int f172722w;

    public WebViewJSSDKVideoItem() {
        this.f172710n = 4;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        try {
            jSONObjectA.put("duration", this.f172722w);
        } catch (JSONException unused) {
        }
        return jSONObjectA;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String b() {
        return "mp4";
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String c() {
        return "video";
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public void d(JSONObject jSONObject) throws JSONException {
        super.d(jSONObject);
        if (jSONObject != null) {
            this.f172722w = jSONObject.optInt("duration");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f172722w);
    }

    public WebViewJSSDKVideoItem(Parcel parcel) {
        super(parcel);
        this.f172722w = parcel.readInt();
    }
}
