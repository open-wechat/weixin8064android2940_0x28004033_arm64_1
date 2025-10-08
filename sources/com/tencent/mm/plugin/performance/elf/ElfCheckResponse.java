package com.tencent.mm.plugin.performance.elf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oe3.f;

/* loaded from: classes6.dex */
public class ElfCheckResponse implements Parcelable {
    public static final Parcelable.Creator<ElfCheckResponse> CREATOR = new f();

    /* renamed from: d */
    public final boolean f144166d;

    /* renamed from: e */
    public final boolean f144167e;

    /* renamed from: f */
    public final long f144168f;

    /* renamed from: g */
    public final boolean f144169g;

    /* renamed from: h */
    public final String f144170h;

    /* renamed from: i */
    public final String f144171i;

    /* renamed from: m */
    public final long f144172m;

    /* renamed from: n */
    public final long f144173n;

    /* renamed from: o */
    public Bundle f144174o;

    public ElfCheckResponse(boolean z16, long j16, boolean z17, boolean z18, String str, String str2, long j17) {
        this.f144169g = z18;
        this.f144166d = z17;
        this.f144171i = str;
        this.f144170h = str2;
        this.f144173n = j17;
        this.f144168f = j16;
        this.f144167e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f144166d + "," + this.f144169g + "," + this.f144172m + "," + this.f144171i + "," + this.f144170h + "," + this.f144173n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f144166d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f144167e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f144168f);
        parcel.writeByte(this.f144169g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f144170h);
        parcel.writeString(this.f144171i);
        parcel.writeLong(this.f144172m);
        parcel.writeLong(this.f144173n);
        parcel.writeBundle(this.f144174o);
    }

    public ElfCheckResponse(Parcel parcel) {
        this.f144166d = parcel.readByte() != 0;
        this.f144167e = parcel.readByte() != 0;
        this.f144168f = parcel.readLong();
        this.f144169g = parcel.readByte() != 0;
        this.f144170h = parcel.readString();
        this.f144171i = parcel.readString();
        this.f144172m = parcel.readLong();
        this.f144173n = parcel.readLong();
        this.f144174o = parcel.readBundle();
    }
}
