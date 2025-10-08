package com.tencent.mm.ipcinvoker.wx_extension;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
final class IPCRunCgi$IPCRunCgiParamsWrapper implements Parcelable {
    public static final Parcelable.Creator<IPCRunCgi$IPCRunCgiParamsWrapper> CREATOR = new c0();

    /* renamed from: d, reason: collision with root package name */
    public String f64412d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f64413e;

    public IPCRunCgi$IPCRunCgiParamsWrapper(Parcel parcel) {
        this.f64412d = parcel.readString();
        this.f64413e = (com.tencent.mm.modelbase.o) com.tencent.mm.ipcinvoker.extension.c.c("com.tencent.mm.ipcinvoker.wx_extension.CommReqRespTransfer", parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f64412d);
        com.tencent.mm.ipcinvoker.extension.c.d(this.f64413e, parcel);
    }
}
