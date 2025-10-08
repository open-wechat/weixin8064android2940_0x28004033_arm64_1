package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class DownloadState implements Parcelable {
    public static final Parcelable.Creator<DownloadState> CREATOR = new r();

    /* renamed from: d */
    public final String f91589d;

    /* renamed from: e */
    public final long f91590e;

    /* renamed from: f */
    public final String f91591f;

    /* renamed from: g */
    public final long f91592g;

    /* renamed from: h */
    public final long f91593h;

    /* renamed from: i */
    public final float f91594i;

    public DownloadState(Parcel parcel, r rVar) {
        this.f91589d = parcel.readString();
        this.f91590e = parcel.readLong();
        this.f91591f = parcel.readString();
        this.f91592g = parcel.readLong();
        this.f91593h = parcel.readLong();
        this.f91594i = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f91589d);
        parcel.writeLong(this.f91590e);
        parcel.writeString(this.f91591f);
        parcel.writeLong(this.f91592g);
        parcel.writeLong(this.f91593h);
        parcel.writeFloat(this.f91594i);
    }
}
