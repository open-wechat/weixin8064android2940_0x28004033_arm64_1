package com.tencent.mm.plugin.facedetect.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class FaceContextData implements Parcelable {
    public static final Parcelable.Creator<FaceContextData> CREATOR = new x();

    /* renamed from: e */
    public static volatile FaceContextData f94413e;

    /* renamed from: d */
    public long f94414d;

    public FaceContextData(Parcel parcel) {
        this.f94414d = -1L;
        this.f94414d = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f94414d);
    }
}
