package com.tencent.mm.plugin.finder.webview;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
class WebViewLongClickHelper$CancelRecogQBarData implements Parcelable {
    public static final Parcelable.Creator<WebViewLongClickHelper$CancelRecogQBarData> CREATOR = new g1();

    /* renamed from: d */
    public final String f128609d;

    /* renamed from: e */
    public final long f128610e;

    public WebViewLongClickHelper$CancelRecogQBarData(String str, long j16) {
        this.f128609d = str;
        this.f128610e = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f128609d);
        parcel.writeLong(this.f128610e);
    }

    public WebViewLongClickHelper$CancelRecogQBarData(Parcel parcel) {
        this.f128609d = parcel.readString();
        this.f128610e = parcel.readLong();
    }
}
