package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
class FloatBallServiceProxy$UpdateBallVisibilityParcel implements Parcelable {
    public static final Parcelable.Creator<FloatBallServiceProxy$UpdateBallVisibilityParcel> CREATOR = new d4();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f87702d;

    /* renamed from: e, reason: collision with root package name */
    public final BallInfo f87703e;

    public FloatBallServiceProxy$UpdateBallVisibilityParcel(boolean z16, BallInfo ballInfo) {
        this.f87702d = z16;
        this.f87703e = ballInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f87702d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f87703e, i16);
    }

    public FloatBallServiceProxy$UpdateBallVisibilityParcel(Parcel parcel) {
        this.f87702d = parcel.readByte() != 0;
        this.f87703e = (BallInfo) parcel.readParcelable(BallInfo.class.getClassLoader());
    }
}
