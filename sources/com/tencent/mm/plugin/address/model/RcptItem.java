package com.tencent.mm.plugin.address.model;

import android.os.Parcel;
import android.os.Parcelable;
import o01.e0;

/* loaded from: classes.dex */
public class RcptItem implements Parcelable {
    public static final Parcelable.Creator<RcptItem> CREATOR = new e0();

    /* renamed from: d */
    public final String f70006d;

    /* renamed from: e */
    public final String f70007e;

    /* renamed from: f */
    public final String f70008f;

    /* renamed from: g */
    public final int f70009g;

    /* renamed from: h */
    public final int f70010h;

    public RcptItem(String str, String str2, String str3) {
        this.f70006d = "";
        this.f70007e = "";
        this.f70008f = "";
        this.f70009g = -1;
        this.f70010h = 0;
        this.f70006d = str;
        this.f70007e = str2;
        this.f70008f = str3;
        if (str2 != null && str2.endsWith("0000000")) {
            this.f70009g = 0;
            return;
        }
        if (str2 != null && str2.endsWith("00000")) {
            this.f70009g = 1;
            this.f70010h = (str2.substring(0, 2) + "0000000").hashCode();
            return;
        }
        if (str2 == null || !str2.endsWith("000")) {
            this.f70009g = 3;
            this.f70010h = (str2.substring(0, 6) + "000").hashCode();
            return;
        }
        this.f70009g = 2;
        this.f70010h = (str2.substring(0, 4) + "00000").hashCode();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f70006d);
        parcel.writeString(this.f70007e);
        parcel.writeString(this.f70008f);
        parcel.writeInt(this.f70009g);
        parcel.writeInt(this.f70010h);
    }

    public RcptItem(Parcel parcel) {
        this.f70006d = "";
        this.f70007e = "";
        this.f70008f = "";
        this.f70009g = -1;
        this.f70010h = 0;
        this.f70006d = parcel.readString();
        this.f70007e = parcel.readString();
        this.f70008f = parcel.readString();
        this.f70009g = parcel.readInt();
        this.f70010h = parcel.readInt();
    }
}
