package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import s8.a;

/* loaded from: classes13.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final long f25770d;

    /* renamed from: e, reason: collision with root package name */
    public final long f25771e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f25772f;

    public PrivateCommand(long j16, byte[] bArr, long j17) {
        this.f25770d = j17;
        this.f25771e = j16;
        this.f25772f = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f25770d);
        parcel.writeLong(this.f25771e);
        byte[] bArr = this.f25772f;
        parcel.writeInt(bArr.length);
        parcel.writeByteArray(bArr);
    }

    public PrivateCommand(Parcel parcel, a aVar) {
        this.f25770d = parcel.readLong();
        this.f25771e = parcel.readLong();
        byte[] bArr = new byte[parcel.readInt()];
        this.f25772f = bArr;
        parcel.readByteArray(bArr);
    }
}
