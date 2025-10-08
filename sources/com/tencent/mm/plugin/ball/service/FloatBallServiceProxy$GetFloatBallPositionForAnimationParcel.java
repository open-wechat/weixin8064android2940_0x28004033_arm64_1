package com.tencent.mm.plugin.ball.service;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
class FloatBallServiceProxy$GetFloatBallPositionForAnimationParcel implements Parcelable {
    public static final Parcelable.Creator<FloatBallServiceProxy$GetFloatBallPositionForAnimationParcel> CREATOR = new q2();

    /* renamed from: d */
    public final int f87692d;

    /* renamed from: e */
    public final int f87693e;

    /* renamed from: f */
    public final int f87694f;

    /* renamed from: g */
    public final Point f87695g;

    public FloatBallServiceProxy$GetFloatBallPositionForAnimationParcel(int i16, int i17, int i18, Point point) {
        this.f87692d = i16;
        this.f87693e = i17;
        this.f87694f = i18;
        this.f87695g = point;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f87692d);
        parcel.writeInt(this.f87693e);
        parcel.writeInt(this.f87694f);
        parcel.writeParcelable(this.f87695g, i16);
    }

    public FloatBallServiceProxy$GetFloatBallPositionForAnimationParcel(Parcel parcel) {
        this.f87692d = parcel.readInt();
        this.f87693e = parcel.readInt();
        this.f87694f = parcel.readInt();
        this.f87695g = (Point) parcel.readParcelable(Point.class.getClassLoader());
    }
}
