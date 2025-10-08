package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class EventLocationBackgroundStateChanged implements Parcelable {
    public static final Parcelable.Creator<EventLocationBackgroundStateChanged> CREATOR = new n1();

    /* renamed from: d */
    public final boolean f74074d;

    public EventLocationBackgroundStateChanged(boolean z16) {
        this.f74074d = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f74074d ? (byte) 1 : (byte) 0);
    }

    public EventLocationBackgroundStateChanged(Parcel parcel) {
        this.f74074d = parcel.readByte() != 0;
    }
}
