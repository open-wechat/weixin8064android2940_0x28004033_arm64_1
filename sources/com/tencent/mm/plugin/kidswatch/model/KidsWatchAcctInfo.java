package com.tencent.mm.plugin.kidswatch.model;

import android.os.Parcel;
import android.os.Parcelable;
import gz2.a;

/* loaded from: classes12.dex */
public class KidsWatchAcctInfo implements Parcelable {
    public static final Parcelable.Creator<KidsWatchAcctInfo> CREATOR = new a();

    /* renamed from: d */
    public final int f134622d;

    /* renamed from: e */
    public final String f134623e;

    /* renamed from: f */
    public final String f134624f;

    /* renamed from: g */
    public final String f134625g;

    /* renamed from: h */
    public final String f134626h;

    public KidsWatchAcctInfo(String str, String str2, String str3, String str4, int i16) {
        this.f134622d = i16;
        this.f134625g = str;
        this.f134623e = str2;
        this.f134626h = str4;
        this.f134624f = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f134622d);
        parcel.writeString(this.f134625g);
        parcel.writeString(this.f134623e);
        parcel.writeString(this.f134626h);
        parcel.writeString(this.f134624f);
    }

    public KidsWatchAcctInfo(Parcel parcel) {
        this.f134622d = parcel.readInt();
        this.f134625g = parcel.readString();
        this.f134623e = parcel.readString();
        this.f134626h = parcel.readString();
        this.f134624f = parcel.readString();
    }
}
