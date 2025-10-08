package com.tencent.mm.plugin.aa.model.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import jz0.l;

/* loaded from: classes7.dex */
public class NetSceneNewAAQueryPFInfo$AALaunchItemParcel implements Parcelable {
    public static final Parcelable.Creator<NetSceneNewAAQueryPFInfo$AALaunchItemParcel> CREATOR = new l();

    /* renamed from: d */
    public String f68226d;

    /* renamed from: e */
    public long f68227e;

    public NetSceneNewAAQueryPFInfo$AALaunchItemParcel(Parcel parcel) {
        this.f68226d = parcel.readString();
        this.f68227e = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AALaunchItemParcel{username='" + this.f68226d + "', amount=" + this.f68227e + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f68226d);
        parcel.writeLong(this.f68227e);
    }
}
