package com.tencent.mm.sandbox.monitor;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
class ErrLog$PreventError implements Parcelable {
    public static final Parcelable.Creator<ErrLog$PreventError> CREATOR = new h();

    /* renamed from: d, reason: collision with root package name */
    public final String f181797d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181798e;

    /* renamed from: f, reason: collision with root package name */
    public final ErrLog$Error f181799f;

    /* renamed from: g, reason: collision with root package name */
    public final String f181800g;

    public ErrLog$PreventError(String str, String str2, ErrLog$Error errLog$Error, String str3) {
        this.f181797d = str;
        this.f181798e = str2;
        this.f181799f = errLog$Error;
        this.f181800g = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PreventError{username='" + this.f181797d + "', tag='" + this.f181798e + "', err=" + this.f181799f + ", processName='" + this.f181800g + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f181797d);
        parcel.writeString(this.f181798e);
        parcel.writeParcelable(this.f181799f, i16);
        parcel.writeString(this.f181800g);
    }

    public ErrLog$PreventError(Parcel parcel) {
        this.f181797d = parcel.readString();
        this.f181798e = parcel.readString();
        this.f181799f = (ErrLog$Error) parcel.readParcelable(ErrLog$Error.class.getClassLoader());
        this.f181800g = parcel.readString();
    }
}
