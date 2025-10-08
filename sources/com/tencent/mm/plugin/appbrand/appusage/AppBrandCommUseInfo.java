package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandCommUseInfo implements Parcelable {
    public static final Parcelable.Creator<AppBrandCommUseInfo> CREATOR = new f0();

    /* renamed from: d */
    public int f71930d;

    /* renamed from: e */
    public int f71931e;

    /* renamed from: f */
    public String f71932f;

    /* renamed from: g */
    public final float f71933g;

    public AppBrandCommUseInfo() {
        this.f71930d = 0;
        this.f71931e = 1;
        this.f71932f = "";
        this.f71933g = 0.0f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f71930d);
        parcel.writeInt(this.f71931e);
        String str = this.f71932f;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        parcel.writeFloat(this.f71933g);
    }

    public AppBrandCommUseInfo(Parcel parcel) {
        this.f71930d = 0;
        this.f71931e = 1;
        this.f71932f = "";
        this.f71933g = 0.0f;
        this.f71930d = parcel.readInt();
        this.f71931e = parcel.readInt();
        this.f71932f = parcel.readString();
        this.f71933g = parcel.readFloat();
    }
}
