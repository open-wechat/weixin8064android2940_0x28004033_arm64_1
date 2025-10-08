package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
class CgiLqtPlanIndex$BannerParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanIndex$BannerParcel> CREATOR = new l();

    /* renamed from: d */
    public String f167544d;

    /* renamed from: e */
    public String f167545e;

    public CgiLqtPlanIndex$BannerParcel(Parcel parcel) {
        this.f167544d = parcel.readString();
        this.f167545e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f167544d);
        parcel.writeString(this.f167545e);
    }
}
