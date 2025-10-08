package com.tencent.mm.ipcinvoker.wx_extension.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.extension.c;
import com.tencent.mm.modelbase.o;
import ff0.a;

/* loaded from: classes8.dex */
public class IPCRunCgiRespWrapper implements Parcelable {
    public static final Parcelable.Creator<IPCRunCgiRespWrapper> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public int f64455d;

    /* renamed from: e, reason: collision with root package name */
    public int f64456e;

    /* renamed from: f, reason: collision with root package name */
    public String f64457f;

    /* renamed from: g, reason: collision with root package name */
    public o f64458g;

    public IPCRunCgiRespWrapper(Parcel parcel) {
        this.f64455d = parcel.readInt();
        this.f64456e = parcel.readInt();
        this.f64457f = parcel.readString();
        this.f64458g = (o) c.c("com.tencent.mm.ipcinvoker.wx_extension.CommReqRespTransfer", parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f64455d);
        parcel.writeInt(this.f64456e);
        parcel.writeString(this.f64457f);
        c.d(this.f64458g, parcel);
    }
}
