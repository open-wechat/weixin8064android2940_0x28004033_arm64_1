package com.tencent.mm.plugin.ball.model;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import gi1.g;

/* loaded from: classes13.dex */
public class BallSizeAndPosInfo implements Parcelable {
    public static final Parcelable.Creator<BallSizeAndPosInfo> CREATOR = new g();

    /* renamed from: d */
    public final Point f87682d;

    /* renamed from: e */
    public final Point f87683e;

    public BallSizeAndPosInfo(Point point, Point point2) {
        this.f87682d = null;
        this.f87683e = null;
        this.f87682d = point;
        this.f87683e = point2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f87682d, i16);
        parcel.writeParcelable(this.f87683e, i16);
    }

    public BallSizeAndPosInfo(Parcel parcel) {
        this.f87682d = null;
        this.f87683e = null;
        this.f87682d = (Point) parcel.readParcelable(getClass().getClassLoader());
        this.f87683e = (Point) parcel.readParcelable(getClass().getClassLoader());
    }
}
