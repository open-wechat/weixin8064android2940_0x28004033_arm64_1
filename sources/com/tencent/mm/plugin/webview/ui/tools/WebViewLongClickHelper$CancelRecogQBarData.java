package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
class WebViewLongClickHelper$CancelRecogQBarData implements Parcelable {
    public static final Parcelable.Creator<WebViewLongClickHelper$CancelRecogQBarData> CREATOR = new t5();

    /* renamed from: d */
    public final String f173723d;

    /* renamed from: e */
    public final long f173724e;

    public WebViewLongClickHelper$CancelRecogQBarData(String str, long j16) {
        this.f173723d = str;
        this.f173724e = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f173723d);
        parcel.writeLong(this.f173724e);
    }

    public WebViewLongClickHelper$CancelRecogQBarData(Parcel parcel) {
        this.f173723d = parcel.readString();
        this.f173724e = parcel.readLong();
    }
}
