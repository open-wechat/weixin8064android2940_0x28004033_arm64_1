package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes10.dex */
class CgiLqtPlanOrderList$MngPlanItemParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanOrderList$MngPlanItemParcel> CREATOR = new s();

    /* renamed from: d */
    public boolean f167575d;

    /* renamed from: e */
    public String f167576e;

    /* renamed from: f */
    public final ArrayList f167577f;

    public CgiLqtPlanOrderList$MngPlanItemParcel() {
        this.f167577f = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f167575d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f167576e);
        parcel.writeList(this.f167577f);
    }

    public CgiLqtPlanOrderList$MngPlanItemParcel(Parcel parcel) {
        this.f167577f = new ArrayList();
        this.f167575d = parcel.readByte() != 0;
        this.f167576e = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f167577f = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
    }
}
