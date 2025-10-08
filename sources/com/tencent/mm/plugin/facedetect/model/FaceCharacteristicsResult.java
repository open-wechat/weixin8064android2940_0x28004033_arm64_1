package com.tencent.mm.plugin.facedetect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.facedetect.FaceProNative;

/* loaded from: classes13.dex */
public class FaceCharacteristicsResult implements Parcelable {
    public static final Parcelable.Creator<FaceCharacteristicsResult> CREATOR = new w();

    /* renamed from: d, reason: collision with root package name */
    public FaceProNative.FaceStatus f94410d;

    /* renamed from: e, reason: collision with root package name */
    public int f94411e;

    /* renamed from: f, reason: collision with root package name */
    public String f94412f;

    public FaceCharacteristicsResult(Parcel parcel) {
        this.f94411e = parcel.readInt();
        this.f94412f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "FaceCharacteristicsResult{mStatus=" + this.f94410d + ", errCode=" + this.f94411e + ", errMsg='" + this.f94412f + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f94410d, i16);
        parcel.writeInt(this.f94411e);
        parcel.writeString(this.f94412f);
    }
}
