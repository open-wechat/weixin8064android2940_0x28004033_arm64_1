package com.google.android.exoplayer2.source.dash.manifest;

import android.os.Parcel;
import android.os.Parcelable;
import v8.a;

/* loaded from: classes3.dex */
public final class RepresentationKey implements Parcelable, Comparable<RepresentationKey> {
    public static final Parcelable.Creator<RepresentationKey> CREATOR = new a();

    /* renamed from: d */
    public final int f25789d;

    /* renamed from: e */
    public final int f25790e;

    /* renamed from: f */
    public final int f25791f;

    public RepresentationKey(int i16, int i17, int i18) {
        this.f25789d = i16;
        this.f25790e = i17;
        this.f25791f = i18;
    }

    @Override // java.lang.Comparable
    public int compareTo(RepresentationKey representationKey) {
        RepresentationKey representationKey2 = representationKey;
        int i16 = this.f25789d - representationKey2.f25789d;
        if (i16 != 0) {
            return i16;
        }
        int i17 = this.f25790e - representationKey2.f25790e;
        return i17 == 0 ? this.f25791f - representationKey2.f25791f : i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f25789d + "." + this.f25790e + "." + this.f25791f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f25789d);
        parcel.writeInt(this.f25790e);
        parcel.writeInt(this.f25791f);
    }
}
