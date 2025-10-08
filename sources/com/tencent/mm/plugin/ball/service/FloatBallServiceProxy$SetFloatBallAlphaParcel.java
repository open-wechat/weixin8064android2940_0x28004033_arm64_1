package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
class FloatBallServiceProxy$SetFloatBallAlphaParcel implements Parcelable {
    public static final Parcelable.Creator<FloatBallServiceProxy$SetFloatBallAlphaParcel> CREATOR = new u3();

    /* renamed from: d, reason: collision with root package name */
    public final float f87700d;

    /* renamed from: e, reason: collision with root package name */
    public final BallInfo f87701e;

    public FloatBallServiceProxy$SetFloatBallAlphaParcel(float f16, BallInfo ballInfo) {
        this.f87700d = f16;
        this.f87701e = ballInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat(this.f87700d);
        parcel.writeParcelable(this.f87701e, i16);
    }

    public FloatBallServiceProxy$SetFloatBallAlphaParcel(Parcel parcel) {
        this.f87700d = parcel.readFloat();
        this.f87701e = (BallInfo) parcel.readParcelable(BallInfo.class.getClassLoader());
    }
}
