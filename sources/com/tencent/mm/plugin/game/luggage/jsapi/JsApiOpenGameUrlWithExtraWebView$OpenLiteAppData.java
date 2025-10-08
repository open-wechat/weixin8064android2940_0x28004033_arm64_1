package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData implements Parcelable {
    public static final Parcelable.Creator<JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData> CREATOR = new o2();

    /* renamed from: d */
    public final Bundle f131167d;

    public JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData(Bundle bundle) {
        this.f131167d = new Bundle();
        this.f131167d = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeBundle(this.f131167d);
    }

    public JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData(Parcel parcel) {
        this.f131167d = new Bundle();
        this.f131167d = parcel.readBundle();
    }
}
