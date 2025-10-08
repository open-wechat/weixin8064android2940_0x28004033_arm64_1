package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
final class FloatBallServiceProxy$FloatBallInfoEventReceiverParcel implements Parcelable {
    public static final Parcelable.Creator<FloatBallServiceProxy$FloatBallInfoEventReceiverParcel> CREATOR = new k2();

    /* renamed from: d, reason: collision with root package name */
    public final BallInfo f87690d;

    /* renamed from: e, reason: collision with root package name */
    public final ResultReceiver f87691e;

    public FloatBallServiceProxy$FloatBallInfoEventReceiverParcel(BallInfo ballInfo, ResultReceiver resultReceiver) {
        this.f87690d = ballInfo;
        this.f87691e = resultReceiver;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f87690d, i16);
        parcel.writeParcelable(this.f87691e, i16);
    }

    public FloatBallServiceProxy$FloatBallInfoEventReceiverParcel(Parcel parcel) {
        this.f87690d = (BallInfo) parcel.readParcelable(BallInfo.class.getClassLoader());
        this.f87691e = (ResultReceiver) parcel.readParcelable(ResultReceiver.class.getClassLoader());
    }
}
