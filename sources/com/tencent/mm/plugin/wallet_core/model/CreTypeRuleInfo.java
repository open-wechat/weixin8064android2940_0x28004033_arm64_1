package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import rf4.r;

/* loaded from: classes10.dex */
public class CreTypeRuleInfo implements Parcelable {
    public static final Parcelable.Creator<CreTypeRuleInfo> CREATOR = new r();

    /* renamed from: d, reason: collision with root package name */
    public int f169595d;

    /* renamed from: e, reason: collision with root package name */
    public CreExtInfo f169596e;

    public CreTypeRuleInfo(Parcel parcel) {
        this.f169595d = parcel.readInt();
        this.f169596e = (CreExtInfo) parcel.readParcelable(CreExtInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f169595d);
        parcel.writeParcelable(this.f169596e, i16);
    }
}
