package com.tencent.mm.modeltalkroom;

import android.os.Parcel;
import android.os.Parcelable;
import wv0.m;

/* loaded from: classes13.dex */
public class VideoGroupMember implements Parcelable {
    public static final Parcelable.Creator<VideoGroupMember> CREATOR = new m();

    /* renamed from: d */
    public int f67494d;

    /* renamed from: e */
    public String f67495e;

    /* renamed from: f */
    public int f67496f;

    /* renamed from: g */
    public int f67497g;

    /* renamed from: h */
    public int f67498h;

    /* renamed from: i */
    public int f67499i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "VideoGroupMember [memberId=" + this.f67494d + ", wxUserName=" + this.f67495e + ", uuid=" + this.f67496f + ", videoStatus=" + this.f67497g + ", videoScreenSharingStatus=" + this.f67498h + ", memberRole=" + this.f67499i + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f67494d);
        String str = this.f67495e;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        parcel.writeInt(this.f67496f);
        parcel.writeInt(this.f67497g);
        parcel.writeInt(this.f67498h);
        parcel.writeInt(this.f67499i);
    }
}
