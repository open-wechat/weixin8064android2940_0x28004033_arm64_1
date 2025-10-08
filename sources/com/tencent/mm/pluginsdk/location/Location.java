package com.tencent.mm.pluginsdk.location;

import android.os.Parcel;
import android.os.Parcelable;
import yo4.j;

/* loaded from: classes.dex */
public class Location implements Parcelable {
    public static final Parcelable.Creator<Location> CREATOR = new j();

    /* renamed from: d */
    public final float f178520d;

    /* renamed from: e */
    public final float f178521e;

    public Location(float f16, float f17) {
        this.f178520d = f16;
        this.f178521e = f17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat(this.f178520d);
        parcel.writeFloat(this.f178521e);
    }

    public Location(Parcel parcel) {
        this.f178520d = parcel.readFloat();
        this.f178521e = parcel.readFloat();
    }
}
