package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
class CgiLqtPlanIndex$MoreRecordsParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanIndex$MoreRecordsParcel> CREATOR = new n();

    /* renamed from: d */
    public String f167549d;

    /* renamed from: e */
    public String f167550e;

    public CgiLqtPlanIndex$MoreRecordsParcel(Parcel parcel) {
        this.f167549d = parcel.readString();
        this.f167550e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f167549d);
        parcel.writeString(this.f167550e);
    }
}
