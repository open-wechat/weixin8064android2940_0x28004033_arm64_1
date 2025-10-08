package com.tencent.mm.plugin.finder.webview;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
class WebViewLongClickHelper$ScanImageData implements Parcelable {
    public static final Parcelable.Creator<WebViewLongClickHelper$ScanImageData> CREATOR = new m1();

    /* renamed from: d */
    public final String f128617d;

    /* renamed from: e */
    public final long f128618e;

    /* renamed from: f */
    public final float f128619f;

    /* renamed from: g */
    public final float f128620g;

    /* renamed from: h */
    public final int f128621h;

    /* renamed from: i */
    public final int f128622i;

    public WebViewLongClickHelper$ScanImageData(String str, long j16, float f16, float f17, int i16, int i17) {
        this.f128617d = str;
        this.f128618e = j16;
        this.f128619f = f16;
        this.f128620g = f17;
        this.f128621h = i16;
        this.f128622i = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f128617d);
        parcel.writeLong(this.f128618e);
        parcel.writeFloat(this.f128619f);
        parcel.writeFloat(this.f128620g);
        parcel.writeInt(this.f128621h);
        parcel.writeInt(this.f128622i);
    }

    public WebViewLongClickHelper$ScanImageData(Parcel parcel) {
        this.f128617d = parcel.readString();
        this.f128618e = parcel.readLong();
        this.f128619f = parcel.readFloat();
        this.f128620g = parcel.readFloat();
        this.f128621h = parcel.readInt();
        this.f128622i = parcel.readInt();
    }
}
