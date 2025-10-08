package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class WebViewJSSDKVoiceItem extends WebViewJSSDKFileItem {
    public static final Parcelable.Creator<WebViewJSSDKVoiceItem> CREATOR = new l4();

    public WebViewJSSDKVoiceItem() {
        this.f172710n = 2;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String b() {
        return "speex";
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String c() {
        return "voice";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
    }
}
