package com.tencent.mm.plugin.brandservice.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import sj1.k0;
import wq4.vs3;

/* loaded from: classes6.dex */
public class TransferResultInfo implements Parcelable {
    public static final Parcelable.Creator<TransferResultInfo> CREATOR = new k0();

    /* renamed from: d, reason: collision with root package name */
    public int f88507d;

    /* renamed from: e, reason: collision with root package name */
    public String f88508e;

    /* renamed from: f, reason: collision with root package name */
    public vs3 f88509f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f88510g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f88511h;

    public TransferResultInfo(Parcel parcel) {
        this.f88507d = parcel.readInt();
        this.f88508e = parcel.readString();
        this.f88510g = parcel.readByte() != 0;
        this.f88511h = parcel.readByte() != 0;
        try {
            int i16 = parcel.readInt();
            if (i16 > 0) {
                this.f88509f = new vs3();
                byte[] bArr = new byte[i16];
                parcel.readByteArray(bArr);
                this.f88509f.parseFrom(bArr);
            }
        } catch (Exception e16) {
            this.f88509f = null;
            m2.n("MicroMsg.TransferResultInfo", e16, "parse jsApiResponse exception", new Object[0]);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format("TransferResultInfo{errCode: %s, errMsg: %s, hasH5Auth: %s, retryForTokenExpired: %s}", Integer.valueOf(this.f88507d), this.f88508e, Boolean.valueOf(this.f88510g), Boolean.valueOf(this.f88511h));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f88507d);
        parcel.writeString(this.f88508e);
        parcel.writeByte(this.f88510g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f88511h ? (byte) 1 : (byte) 0);
        try {
            vs3 vs3Var = this.f88509f;
            if (vs3Var != null) {
                byte[] byteArray = vs3Var.toByteArray();
                if (byteArray == null || byteArray.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(byteArray.length);
                    parcel.writeByteArray(byteArray);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TransferResultInfo", e16, "writeToParcel exception", new Object[0]);
            parcel.writeInt(0);
        }
    }
}
