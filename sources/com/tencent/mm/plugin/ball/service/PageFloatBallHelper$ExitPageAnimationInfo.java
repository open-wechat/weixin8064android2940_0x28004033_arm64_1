package com.tencent.mm.plugin.ball.service;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
class PageFloatBallHelper$ExitPageAnimationInfo implements Parcelable {
    public static final Parcelable.Creator<PageFloatBallHelper$ExitPageAnimationInfo> CREATOR = new w4();

    /* renamed from: d */
    public int f87704d;

    /* renamed from: e */
    public int f87705e;

    /* renamed from: f */
    public Bitmap f87706f;

    public PageFloatBallHelper$ExitPageAnimationInfo(Parcel parcel) {
        this.f87704d = parcel.readInt();
        this.f87705e = parcel.readInt();
        this.f87706f = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f87704d);
        parcel.writeInt(this.f87705e);
        parcel.writeParcelable(this.f87706f, i16);
    }
}
