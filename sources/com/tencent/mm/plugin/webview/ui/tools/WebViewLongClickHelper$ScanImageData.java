package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
class WebViewLongClickHelper$ScanImageData implements Parcelable {
    public static final Parcelable.Creator<WebViewLongClickHelper$ScanImageData> CREATOR = new z5();

    /* renamed from: d */
    public final String f173731d;

    /* renamed from: e */
    public final long f173732e;

    /* renamed from: f */
    public final float f173733f;

    /* renamed from: g */
    public final float f173734g;

    /* renamed from: h */
    public final int f173735h;

    /* renamed from: i */
    public final int f173736i;

    public WebViewLongClickHelper$ScanImageData(String str, long j16, float f16, float f17, int i16, int i17) {
        this.f173731d = str;
        this.f173732e = j16;
        this.f173733f = f16;
        this.f173734g = f17;
        this.f173735h = i16;
        this.f173736i = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f173731d);
        parcel.writeLong(this.f173732e);
        parcel.writeFloat(this.f173733f);
        parcel.writeFloat(this.f173734g);
        parcel.writeInt(this.f173735h);
        parcel.writeInt(this.f173736i);
    }

    public WebViewLongClickHelper$ScanImageData(Parcel parcel) {
        this.f173731d = parcel.readString();
        this.f173732e = parcel.readLong();
        this.f173733f = parcel.readFloat();
        this.f173734g = parcel.readFloat();
        this.f173735h = parcel.readInt();
        this.f173736i = parcel.readInt();
    }
}
