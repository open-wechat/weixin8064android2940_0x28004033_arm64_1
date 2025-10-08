package com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan;

import android.os.Parcel;
import android.os.Parcelable;
import l41.b0;

/* loaded from: classes8.dex */
public class ScanSettingsCompat implements Parcelable {
    public static final Parcelable.Creator<ScanSettingsCompat> CREATOR = new b0();

    /* renamed from: d */
    public final int f75607d;

    /* renamed from: e */
    public final int f75608e;

    /* renamed from: f */
    public final long f75609f;

    public ScanSettingsCompat(int i16, int i17, long j16, b0 b0Var) {
        this.f75607d = i16;
        this.f75608e = i17;
        this.f75609f = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f75607d);
        parcel.writeInt(this.f75608e);
        parcel.writeLong(this.f75609f);
    }

    public ScanSettingsCompat(Parcel parcel, b0 b0Var) {
        this.f75607d = parcel.readInt();
        this.f75608e = parcel.readInt();
        this.f75609f = parcel.readLong();
    }
}
