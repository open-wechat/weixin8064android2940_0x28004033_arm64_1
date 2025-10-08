package com.tencent.mm.plugin.finder.model;

import android.os.Parcel;
import android.os.Parcelable;
import sf2.i5;

/* loaded from: classes.dex */
public class MediaSelectedData implements Parcelable {
    public static final Parcelable.Creator<MediaSelectedData> CREATOR = new i5();

    /* renamed from: d */
    public final String f114506d;

    /* renamed from: e */
    public final String f114507e;

    /* renamed from: f */
    public final int f114508f;

    public MediaSelectedData(Parcel parcel) {
        this.f114506d = parcel.readString();
        this.f114507e = parcel.readString();
        this.f114508f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MediaSelectedData{path='" + this.f114506d + "', thumbPath='" + this.f114507e + "', type=" + this.f114508f + ", cropInfo=null}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f114506d);
        parcel.writeString(this.f114507e);
        parcel.writeInt(this.f114508f);
    }
}
