package com.appaac.haptic.sync;

import android.os.Parcel;
import android.os.Parcelable;
import i7.c;

/* loaded from: classes12.dex */
public class VibrationPattern implements Parcelable {
    public static final Parcelable.Creator<VibrationPattern> CREATOR = new c();

    /* renamed from: d */
    public final String f25619d;

    /* renamed from: e */
    public final int f25620e;

    /* renamed from: f */
    public final int f25621f;

    public VibrationPattern(String str, int i16, int i17) {
        this.f25619d = str;
        this.f25620e = i16;
        this.f25621f = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "loop='" + this.f25620e + "',interval='" + this.f25621f + "'," + this.f25619d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25619d);
        parcel.writeInt(this.f25620e);
        parcel.writeInt(this.f25621f);
    }

    public VibrationPattern(Parcel parcel) {
        this.f25619d = parcel.readString();
        this.f25620e = parcel.readInt();
        this.f25621f = parcel.readInt();
    }
}
