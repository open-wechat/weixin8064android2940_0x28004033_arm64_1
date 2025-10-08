package com.tencent.mm.plugin.lite.api;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
class IPCCallbackData implements Parcelable {
    public static final Parcelable.Creator<IPCCallbackData> CREATOR = new j();

    /* renamed from: d */
    public boolean f134913d;

    /* renamed from: e */
    public boolean f134914e;

    /* renamed from: f */
    public String f134915f;

    /* renamed from: g */
    public String f134916g;

    public IPCCallbackData() {
        this.f134913d = false;
        this.f134914e = false;
        this.f134915f = null;
        this.f134916g = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f134913d ? 1 : 0);
        parcel.writeInt(this.f134914e ? 1 : 0);
        parcel.writeString(this.f134915f);
        parcel.writeString(this.f134916g);
    }

    public IPCCallbackData(Parcel parcel) {
        this.f134913d = false;
        this.f134914e = false;
        this.f134915f = null;
        this.f134916g = null;
        this.f134913d = parcel.readInt() == 1;
        this.f134914e = parcel.readInt() == 1;
        this.f134915f = parcel.readString();
        this.f134916g = parcel.readString();
    }
}
