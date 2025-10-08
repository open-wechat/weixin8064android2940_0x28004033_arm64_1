package com.tencent.mm.compatible.deviceinfo;

import android.os.Parcel;
import android.os.Parcelable;
import vn.l1;

/* loaded from: classes10.dex */
public class MediaCodecProxyUtils$MediaCodecRetryInfo implements Parcelable {
    public static final Parcelable.Creator<MediaCodecProxyUtils$MediaCodecRetryInfo> CREATOR = new l1();

    /* renamed from: d */
    public final int f61680d;

    public MediaCodecProxyUtils$MediaCodecRetryInfo(Parcel parcel) {
        this.f61680d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f61680d);
    }
}
