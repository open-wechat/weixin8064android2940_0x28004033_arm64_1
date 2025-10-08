package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class MMBackgroundRunningOperationParcel implements Parcelable {
    public static final Parcelable.Creator<MMBackgroundRunningOperationParcel> CREATOR = new f1();

    /* renamed from: d */
    public String f72528d;

    /* renamed from: e */
    public int f72529e;

    /* renamed from: f */
    public int f72530f;

    public MMBackgroundRunningOperationParcel(Parcel parcel) {
        this.f72528d = parcel.readString();
        this.f72529e = parcel.readInt();
        this.f72530f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "operation{appId='" + this.f72528d + "', usage=" + this.f72529e + ", operation=" + this.f72530f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72528d);
        parcel.writeInt(this.f72529e);
        parcel.writeInt(this.f72530f);
    }
}
