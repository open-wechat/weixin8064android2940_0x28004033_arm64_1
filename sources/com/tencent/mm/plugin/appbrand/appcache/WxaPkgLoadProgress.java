package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class WxaPkgLoadProgress implements Parcelable {
    public static final Parcelable.Creator<WxaPkgLoadProgress> CREATOR = new v8();

    /* renamed from: d */
    public final int f71033d;

    /* renamed from: e */
    public final long f71034e;

    /* renamed from: f */
    public final long f71035f;

    public WxaPkgLoadProgress(int i16, long j16, long j17) {
        this.f71033d = 0;
        this.f71034e = -1L;
        this.f71035f = -1L;
        this.f71033d = i16;
        this.f71034e = j16;
        this.f71035f = j17;
        if (i16 > 0 || j16 <= 0 || j17 <= 0) {
            return;
        }
        this.f71033d = Math.max(Math.round((j16 / j17) * 100.0f), 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WxaPkgLoadProgress{progress=" + this.f71033d + ", writtenLength=" + this.f71034e + ", totalLength=" + this.f71035f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f71033d);
        parcel.writeLong(this.f71034e);
        parcel.writeLong(this.f71035f);
    }

    public WxaPkgLoadProgress(Parcel parcel) {
        this.f71033d = 0;
        this.f71034e = -1L;
        this.f71035f = -1L;
        this.f71033d = parcel.readInt();
        this.f71034e = parcel.readLong();
        this.f71035f = parcel.readLong();
    }
}
