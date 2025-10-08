package com.tencent.mm.modeltalkroom;

import android.os.Parcel;
import android.os.Parcelable;
import wv0.k;

/* loaded from: classes3.dex */
public class SubscribeVideoMember implements Parcelable {
    public static final Parcelable.Creator<SubscribeVideoMember> CREATOR = new k();

    /* renamed from: d */
    public int f67493d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SubscribeVideoMember{memberId=" + this.f67493d + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f67493d);
    }
}
