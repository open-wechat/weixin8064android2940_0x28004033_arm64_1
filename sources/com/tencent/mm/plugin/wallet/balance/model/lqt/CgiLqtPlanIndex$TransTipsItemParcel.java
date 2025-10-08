package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
class CgiLqtPlanIndex$TransTipsItemParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanIndex$TransTipsItemParcel> CREATOR = new q();

    /* renamed from: d */
    public String f167573d;

    /* renamed from: e */
    public String f167574e;

    public CgiLqtPlanIndex$TransTipsItemParcel(Parcel parcel) {
        this.f167573d = parcel.readString();
        this.f167574e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f167573d);
        parcel.writeString(this.f167574e);
    }
}
