package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandBackgroundRunningOperationParcel implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundRunningOperationParcel> CREATOR = new u();

    /* renamed from: d */
    public String f72515d;

    /* renamed from: e */
    public int f72516e;

    /* renamed from: f */
    public int f72517f;

    /* renamed from: g */
    public int f72518g;

    /* renamed from: h */
    public String f72519h;

    /* renamed from: i */
    public String f72520i;

    /* renamed from: m */
    public String f72521m;

    /* renamed from: n */
    public String f72522n;

    /* renamed from: o */
    public String f72523o;

    /* renamed from: p */
    public int f72524p;

    /* renamed from: q */
    public String f72525q;

    /* renamed from: r */
    public boolean f72526r;

    public AppBrandBackgroundRunningOperationParcel() {
        this.f72524p = -1;
        this.f72526r = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "operation{appId='" + this.f72515d + "', versionType=" + this.f72516e + ", usage=" + this.f72517f + ", operation=" + this.f72518g + ", uiclass='" + this.f72519h + "', name='" + this.f72520i + "', icon='" + this.f72521m + "', username='" + this.f72522n + "', process='" + this.f72523o + "', customNotificationLogicClassName='" + this.f72525q + "', justNotify=" + this.f72526r + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72515d);
        parcel.writeInt(this.f72516e);
        parcel.writeInt(this.f72517f);
        parcel.writeInt(this.f72518g);
        parcel.writeString(this.f72519h);
        parcel.writeString(this.f72520i);
        parcel.writeString(this.f72521m);
        parcel.writeString(this.f72522n);
        parcel.writeString(this.f72523o);
        parcel.writeString(this.f72525q);
        parcel.writeInt(this.f72524p);
    }

    public AppBrandBackgroundRunningOperationParcel(Parcel parcel) {
        this.f72524p = -1;
        this.f72526r = false;
        this.f72515d = parcel.readString();
        this.f72516e = parcel.readInt();
        this.f72517f = parcel.readInt();
        this.f72518g = parcel.readInt();
        this.f72519h = parcel.readString();
        this.f72520i = parcel.readString();
        this.f72521m = parcel.readString();
        this.f72522n = parcel.readString();
        this.f72523o = parcel.readString();
        this.f72525q = parcel.readString();
        this.f72524p = parcel.readInt();
    }
}
