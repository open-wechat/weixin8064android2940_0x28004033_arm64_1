package com.tencent.mm.plugin.gallery.model;

import android.os.Parcel;
import android.os.Parcelable;
import ft2.c2;

/* loaded from: classes8.dex */
public class SelectedItem implements Parcelable {
    public static final Parcelable.Creator<SelectedItem> CREATOR = new c2();

    /* renamed from: d */
    public final String f130064d;

    /* renamed from: e */
    public final long f130065e;

    public SelectedItem(Parcel parcel) {
        this.f130064d = parcel.readString();
        this.f130065e = parcel.readLong();
        parcel.createFloatArray();
        throw null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj instanceof SelectedItem ? ((SelectedItem) obj).f130065e == this.f130065e : super.equals(obj);
    }

    public int hashCode() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f130064d);
        parcel.writeLong(this.f130065e);
        throw null;
    }
}
