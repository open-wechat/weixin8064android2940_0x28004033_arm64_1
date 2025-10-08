package com.tencent.mm.plugin.downloader_app.api;

import android.os.Parcel;
import android.os.Parcelable;
import ts1.d;

/* loaded from: classes.dex */
public class DownloadWidgetTaskInfo implements Parcelable {
    public static final Parcelable.Creator<DownloadWidgetTaskInfo> CREATOR = new d();

    /* renamed from: d */
    public String f91864d;

    /* renamed from: e */
    public long f91865e;

    /* renamed from: f */
    public String f91866f;

    /* renamed from: g */
    public int f91867g;

    /* renamed from: h */
    public boolean f91868h;

    /* renamed from: i */
    public float f91869i;

    /* renamed from: m */
    public int f91870m;

    public DownloadWidgetTaskInfo(Parcel parcel, d dVar) {
        this.f91864d = parcel.readString();
        this.f91865e = parcel.readLong();
        this.f91866f = parcel.readString();
        this.f91867g = parcel.readInt();
        this.f91868h = parcel.readInt() == 1;
        this.f91869i = parcel.readFloat();
        this.f91870m = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f91864d);
        parcel.writeLong(this.f91865e);
        parcel.writeString(this.f91866f);
        parcel.writeInt(this.f91867g);
        parcel.writeInt(this.f91868h ? 1 : 0);
        parcel.writeFloat(this.f91869i);
        parcel.writeInt(this.f91870m);
    }
}
