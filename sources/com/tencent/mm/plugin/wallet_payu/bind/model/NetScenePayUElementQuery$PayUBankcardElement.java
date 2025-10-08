package com.tencent.mm.plugin.wallet_payu.bind.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class NetScenePayUElementQuery$PayUBankcardElement implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public String f171195d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f171196e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f171197f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f171198g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f171199h = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f171195d);
        parcel.writeString(this.f171196e);
        parcel.writeString(this.f171197f);
        parcel.writeString(this.f171198g);
        parcel.writeString(this.f171199h);
    }
}
