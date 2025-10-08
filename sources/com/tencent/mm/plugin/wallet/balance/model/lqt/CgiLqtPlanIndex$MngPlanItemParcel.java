package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes10.dex */
class CgiLqtPlanIndex$MngPlanItemParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanIndex$MngPlanItemParcel> CREATOR = new m();

    /* renamed from: d */
    public boolean f167546d;

    /* renamed from: e */
    public String f167547e;

    /* renamed from: f */
    public final ArrayList f167548f;

    public CgiLqtPlanIndex$MngPlanItemParcel() {
        this.f167548f = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f167546d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f167547e);
        parcel.writeList(this.f167548f);
    }

    public CgiLqtPlanIndex$MngPlanItemParcel(Parcel parcel) {
        this.f167548f = new ArrayList();
        this.f167546d = parcel.readByte() != 0;
        this.f167547e = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f167548f = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
    }
}
