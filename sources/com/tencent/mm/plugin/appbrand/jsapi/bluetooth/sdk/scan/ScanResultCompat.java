package com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import l41.a0;
import l41.w;
import l41.z;

/* loaded from: classes8.dex */
public class ScanResultCompat implements Parcelable {
    public static final Parcelable.Creator<ScanResultCompat> CREATOR = new a0();

    /* renamed from: d, reason: collision with root package name */
    public BluetoothDevice f75602d;

    /* renamed from: e, reason: collision with root package name */
    public z f75603e;

    /* renamed from: f, reason: collision with root package name */
    public int f75604f;

    /* renamed from: g, reason: collision with root package name */
    public long f75605g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f75606h;

    public ScanResultCompat(ScanResult scanResult) {
        this.f75602d = scanResult.getDevice();
        ScanRecord scanRecord = scanResult.getScanRecord();
        if (scanRecord != null) {
            this.f75603e = z.a(scanRecord.getBytes());
        }
        this.f75604f = scanResult.getRssi();
        this.f75605g = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f75606h = Boolean.valueOf(scanResult.isConnectable());
        } else {
            this.f75606h = null;
        }
    }

    public BluetoothDevice a() {
        BluetoothDevice bluetoothDevice = this.f75602d;
        if (bluetoothDevice != null) {
            return bluetoothDevice;
        }
        return null;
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
        ScanResultCompat scanResultCompat = (ScanResultCompat) obj;
        return w.b(this.f75602d, scanResultCompat.f75602d) && this.f75604f == scanResultCompat.f75604f && w.b(this.f75603e, scanResultCompat.f75603e) && this.f75605g == scanResultCompat.f75605g;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f75602d, Integer.valueOf(this.f75604f), this.f75603e, Long.valueOf(this.f75605g)});
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ScanResult{mDevice=");
        sb6.append(this.f75602d);
        sb6.append(", mScanRecord=");
        z zVar = this.f75603e;
        sb6.append(zVar == null ? "null" : zVar.toString());
        sb6.append(", mRssi=");
        sb6.append(this.f75604f);
        sb6.append(", mTimestampNanos=");
        sb6.append(this.f75605g);
        sb6.append('}');
        return sb6.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        if (this.f75602d != null) {
            parcel.writeInt(1);
            this.f75602d.writeToParcel(parcel, i16);
        } else {
            parcel.writeInt(0);
        }
        if (this.f75603e != null) {
            parcel.writeInt(1);
            parcel.writeByteArray(this.f75603e.f295683g);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f75604f);
        parcel.writeLong(this.f75605g);
        Boolean bool = this.f75606h;
        parcel.writeInt(bool == null ? -1 : bool.booleanValue());
    }

    public ScanResultCompat(Parcel parcel, a0 a0Var) {
        if (parcel.readInt() == 1) {
            this.f75602d = (BluetoothDevice) BluetoothDevice.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 1) {
            this.f75603e = z.a(parcel.createByteArray());
        }
        this.f75604f = parcel.readInt();
        this.f75605g = parcel.readLong();
        int i16 = parcel.readInt();
        if (-1 == i16) {
            this.f75606h = null;
        } else {
            this.f75606h = Boolean.valueOf(1 == i16);
        }
    }
}
