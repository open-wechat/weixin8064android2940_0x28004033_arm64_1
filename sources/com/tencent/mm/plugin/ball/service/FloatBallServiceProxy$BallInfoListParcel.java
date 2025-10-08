package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.List;

/* loaded from: classes6.dex */
class FloatBallServiceProxy$BallInfoListParcel implements Parcelable {
    public static final Parcelable.Creator<FloatBallServiceProxy$BallInfoListParcel> CREATOR = new b2();

    /* renamed from: d, reason: collision with root package name */
    public final List f87689d;

    public FloatBallServiceProxy$BallInfoListParcel(List list) {
        this.f87689d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedList(this.f87689d);
    }

    public FloatBallServiceProxy$BallInfoListParcel(Parcel parcel) {
        this.f87689d = parcel.createTypedArrayList(BallInfo.CREATOR);
    }
}
