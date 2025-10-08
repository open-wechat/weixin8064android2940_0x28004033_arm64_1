package com.tencent.mm.pluginsdk.nfc;

import android.os.Parcel;
import android.os.Parcelable;
import np4.a;

/* loaded from: classes7.dex */
public class NfcAID implements Parcelable {
    public static final Parcelable.Creator<NfcAID> CREATOR = new a();

    /* renamed from: d */
    public final String f179212d;

    /* renamed from: e */
    public final String f179213e;

    public NfcAID(Parcel parcel) {
        this.f179212d = null;
        this.f179213e = null;
        this.f179212d = parcel.readString();
        this.f179213e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f179212d);
        parcel.writeString(this.f179213e);
    }
}
