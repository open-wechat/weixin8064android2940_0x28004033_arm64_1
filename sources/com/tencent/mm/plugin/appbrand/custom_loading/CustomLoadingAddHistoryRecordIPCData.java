package com.tencent.mm.plugin.appbrand.custom_loading;

import android.os.Parcel;
import android.os.Parcelable;
import k21.a;

/* loaded from: classes8.dex */
public class CustomLoadingAddHistoryRecordIPCData implements Parcelable {
    public static final Parcelable.Creator<CustomLoadingAddHistoryRecordIPCData> CREATOR = new a();

    /* renamed from: d */
    public String f73124d;

    /* renamed from: e */
    public int f73125e;

    /* renamed from: f */
    public int f73126f;

    /* renamed from: g */
    public String f73127g;

    public CustomLoadingAddHistoryRecordIPCData(Parcel parcel) {
        this.f73124d = parcel.readString();
        this.f73125e = parcel.readInt();
        this.f73126f = parcel.readInt();
        this.f73127g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73124d);
        parcel.writeInt(this.f73125e);
        parcel.writeInt(this.f73126f);
        parcel.writeString(this.f73127g);
    }
}
