package com.tencent.mm.plugin.wallet_core.id_verify.model;

import android.os.Parcel;
import android.os.Parcelable;
import pf4.m;

/* loaded from: classes10.dex */
public class Profession implements Parcelable {
    public static final Parcelable.Creator<Profession> CREATOR = new m();

    /* renamed from: d */
    public final String f169402d;

    /* renamed from: e */
    public final int f169403e;

    public Profession(String str, int i16) {
        this.f169402d = str;
        this.f169403e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f169402d);
        parcel.writeInt(this.f169403e);
    }

    public Profession(Parcel parcel) {
        this.f169402d = parcel.readString();
        this.f169403e = parcel.readInt();
    }
}
