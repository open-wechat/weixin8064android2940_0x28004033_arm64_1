package com.tencent.mm.plugin.appbrand.custom_loading;

import android.os.Parcel;
import android.os.Parcelable;
import k21.o;

/* loaded from: classes8.dex */
public class CustomLoadingUpdateRecordIPCData implements Parcelable {
    public static final Parcelable.Creator<CustomLoadingUpdateRecordIPCData> CREATOR = new o();

    /* renamed from: d */
    public boolean f73130d;

    /* renamed from: e */
    public String f73131e;

    /* renamed from: f */
    public int f73132f;

    public CustomLoadingUpdateRecordIPCData(Parcel parcel) {
        this.f73131e = parcel.readString();
        this.f73132f = parcel.readInt();
        this.f73130d = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73131e);
        parcel.writeInt(this.f73132f);
        parcel.writeInt(this.f73130d ? 1 : 0);
    }
}
