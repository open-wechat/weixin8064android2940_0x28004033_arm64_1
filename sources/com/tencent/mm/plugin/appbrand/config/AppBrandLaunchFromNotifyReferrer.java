package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.h0;

/* loaded from: classes7.dex */
public final class AppBrandLaunchFromNotifyReferrer implements Parcelable {
    public static final Parcelable.Creator<AppBrandLaunchFromNotifyReferrer> CREATOR = new h0();

    /* renamed from: d */
    public String f72886d;

    /* renamed from: e */
    public int f72887e;

    /* renamed from: f */
    public int f72888f;

    /* renamed from: g */
    public String f72889g;

    /* renamed from: h */
    public String f72890h;

    /* renamed from: i */
    public int f72891i;

    /* renamed from: m */
    public String f72892m;

    public AppBrandLaunchFromNotifyReferrer(Parcel parcel, h0 h0Var) {
        this.f72886d = parcel.readString();
        this.f72887e = parcel.readInt();
        this.f72888f = parcel.readInt();
        this.f72889g = parcel.readString();
        this.f72890h = parcel.readString();
        this.f72891i = parcel.readInt();
        this.f72892m = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppBrandLaunchFromNotifyReferrer{appId=" + this.f72886d + ", uin='" + this.f72887e + "', readscene='" + this.f72888f + "', appbrandPushMsgId='" + this.f72889g + "', content='" + this.f72890h + "', opLocation='" + this.f72891i + "', reportSessionId='" + this.f72892m + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72886d);
        parcel.writeInt(this.f72887e);
        parcel.writeInt(this.f72888f);
        parcel.writeString(this.f72889g);
        parcel.writeString(this.f72890h);
        parcel.writeInt(this.f72891i);
        parcel.writeString(this.f72892m);
    }
}
