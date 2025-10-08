package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import rf4.q;

/* loaded from: classes10.dex */
public class CreExtInfo implements Parcelable {
    public static final Parcelable.Creator<CreExtInfo> CREATOR = new q();

    /* renamed from: d */
    public int f169591d;

    /* renamed from: e */
    public int f169592e;

    /* renamed from: f */
    public int f169593f;

    /* renamed from: g */
    public int f169594g;

    public CreExtInfo(Parcel parcel) {
        this.f169591d = parcel.readInt();
        this.f169592e = parcel.readInt();
        this.f169593f = parcel.readInt();
        this.f169594g = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f169591d);
        parcel.writeInt(this.f169592e);
        parcel.writeInt(this.f169593f);
        parcel.writeInt(this.f169594g);
    }
}
