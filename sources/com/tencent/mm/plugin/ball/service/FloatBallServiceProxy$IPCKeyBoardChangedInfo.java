package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
class FloatBallServiceProxy$IPCKeyBoardChangedInfo implements Parcelable {
    public static final Parcelable.Creator<FloatBallServiceProxy$IPCKeyBoardChangedInfo> CREATOR = new v2();

    /* renamed from: d */
    public int f87696d;

    /* renamed from: e */
    public int f87697e;

    /* renamed from: f */
    public boolean f87698f;

    /* renamed from: g */
    public long f87699g;

    public FloatBallServiceProxy$IPCKeyBoardChangedInfo(int i16, int i17, boolean z16, long j16) {
        this.f87696d = i16;
        this.f87697e = i17;
        this.f87698f = z16;
        this.f87699g = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f87696d);
        parcel.writeInt(this.f87697e);
        parcel.writeByte(this.f87698f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f87699g);
    }

    public FloatBallServiceProxy$IPCKeyBoardChangedInfo(Parcel parcel) {
        this.f87696d = parcel.readInt();
        this.f87697e = parcel.readInt();
        this.f87698f = parcel.readByte() != 0;
        this.f87699g = parcel.readLong();
    }
}
