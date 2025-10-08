package com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.Arrays;
import l41.w;
import l41.y;

/* loaded from: classes8.dex */
public class ScanFilterCompat implements Parcelable {
    public static final Parcelable.Creator<ScanFilterCompat> CREATOR = new y();

    /* renamed from: d */
    public final String f75592d;

    /* renamed from: e */
    public final String f75593e;

    /* renamed from: f */
    public final ParcelUuid f75594f;

    /* renamed from: g */
    public final ParcelUuid f75595g;

    /* renamed from: h */
    public final ParcelUuid f75596h;

    /* renamed from: i */
    public final byte[] f75597i;

    /* renamed from: m */
    public final byte[] f75598m;

    /* renamed from: n */
    public final int f75599n;

    /* renamed from: o */
    public final byte[] f75600o;

    /* renamed from: p */
    public final byte[] f75601p;

    public ScanFilterCompat(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, byte[] bArr, byte[] bArr2, int i16, byte[] bArr3, byte[] bArr4, y yVar) {
        this.f75592d = str;
        this.f75594f = parcelUuid;
        this.f75595g = parcelUuid2;
        this.f75593e = str2;
        this.f75596h = parcelUuid3;
        this.f75597i = bArr;
        this.f75598m = bArr2;
        this.f75599n = i16;
        this.f75600o = bArr3;
        this.f75601p = bArr4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScanFilterCompat scanFilterCompat = (ScanFilterCompat) obj;
        return w.b(this.f75592d, scanFilterCompat.f75592d) && w.b(this.f75593e, scanFilterCompat.f75593e) && this.f75599n == scanFilterCompat.f75599n && w.a(this.f75600o, scanFilterCompat.f75600o) && w.a(this.f75601p, scanFilterCompat.f75601p) && w.a(this.f75596h, scanFilterCompat.f75596h) && w.a(this.f75597i, scanFilterCompat.f75597i) && w.a(this.f75598m, scanFilterCompat.f75598m) && w.b(this.f75594f, scanFilterCompat.f75594f) && w.b(this.f75595g, scanFilterCompat.f75595g);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f75592d, this.f75593e, Integer.valueOf(this.f75599n), this.f75600o, this.f75601p, this.f75596h, this.f75597i, this.f75598m, this.f75594f, this.f75595g});
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("BluetoothLeScanFilter [mDeviceName=");
        sb6.append(this.f75592d);
        sb6.append(", mDeviceAddress=");
        sb6.append(this.f75593e);
        sb6.append(", mUuid=");
        sb6.append(this.f75594f);
        sb6.append(", mUuidMask=");
        sb6.append(this.f75595g);
        sb6.append(", mServiceDataUuid=");
        ParcelUuid parcelUuid = this.f75596h;
        sb6.append(parcelUuid == null ? "null" : parcelUuid.toString());
        sb6.append(", mServiceData=");
        sb6.append(Arrays.toString(this.f75597i));
        sb6.append(", mServiceDataMask=");
        sb6.append(Arrays.toString(this.f75598m));
        sb6.append(", mManufacturerId=");
        sb6.append(this.f75599n);
        sb6.append(", mManufacturerData=");
        sb6.append(Arrays.toString(this.f75600o));
        sb6.append(", mManufacturerDataMask=");
        sb6.append(Arrays.toString(this.f75601p));
        sb6.append("]");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        String str = this.f75592d;
        parcel.writeInt(str == null ? 0 : 1);
        if (str != null) {
            parcel.writeString(str);
        }
        String str2 = this.f75593e;
        parcel.writeInt(str2 == null ? 0 : 1);
        if (str2 != null) {
            parcel.writeString(str2);
        }
        ParcelUuid parcelUuid = this.f75594f;
        parcel.writeInt(parcelUuid == null ? 0 : 1);
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i16);
            ParcelUuid parcelUuid2 = this.f75595g;
            parcel.writeInt(parcelUuid2 == null ? 0 : 1);
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i16);
            }
        }
        ParcelUuid parcelUuid3 = this.f75596h;
        parcel.writeInt(parcelUuid3 == null ? 0 : 1);
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i16);
            byte[] bArr = this.f75597i;
            parcel.writeInt(bArr == null ? 0 : 1);
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(bArr);
                byte[] bArr2 = this.f75598m;
                parcel.writeInt(bArr2 == null ? 0 : 1);
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(bArr2);
                }
            }
        }
        parcel.writeInt(this.f75599n);
        byte[] bArr3 = this.f75600o;
        parcel.writeInt(bArr3 == null ? 0 : 1);
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(bArr3);
            byte[] bArr4 = this.f75601p;
            parcel.writeInt(bArr4 != null ? 1 : 0);
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(bArr4);
            }
        }
    }
}
