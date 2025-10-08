package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import wq4.xb;

/* loaded from: classes4.dex */
class AxAuthData implements Parcelable {
    public static final Parcelable.Creator<AxAuthData> CREATOR = new g();

    /* renamed from: d, reason: collision with root package name */
    public xb f67800d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f67801e;

    public AxAuthData(Parcel parcel) {
        try {
            xb xbVar = new xb();
            this.f67800d = xbVar;
            xbVar.parseFrom(parcel.createByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AxAuthData", e16, "sessionKey.parseFrom", new Object[0]);
        }
        this.f67801e = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        try {
            parcel.writeByteArray(this.f67800d.toByteArray());
            parcel.writeByteArray(this.f67801e);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AxAuthData", e16, "writeToParcel", new Object[0]);
        }
    }
}
