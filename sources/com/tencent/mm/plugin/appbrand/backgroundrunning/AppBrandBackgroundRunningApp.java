package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes8.dex */
public class AppBrandBackgroundRunningApp implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundRunningApp> CREATOR = new h();

    /* renamed from: d */
    public String f72504d;

    /* renamed from: e */
    public int f72505e;

    /* renamed from: f */
    public int f72506f;

    /* renamed from: g */
    public String f72507g;

    /* renamed from: h */
    public String f72508h;

    /* renamed from: i */
    public String f72509i;

    /* renamed from: m */
    public String f72510m;

    /* renamed from: n */
    public String f72511n;

    /* renamed from: o */
    public String f72512o;

    public AppBrandBackgroundRunningApp(Parcel parcel) {
        this.f72504d = parcel.readString();
        this.f72505e = parcel.readInt();
        this.f72506f = parcel.readInt();
        this.f72507g = parcel.readString();
        this.f72508h = parcel.readString();
        this.f72509i = parcel.readString();
        this.f72510m = parcel.readString();
        this.f72511n = parcel.readString();
        this.f72512o = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f72504d, ((AppBrandBackgroundRunningApp) obj).f72504d);
    }

    public int hashCode() {
        return Objects.hash(this.f72504d);
    }

    public String toString() {
        return "AppBrandBackgroundRunningApp{appId='" + this.f72504d + "', versionType=" + this.f72505e + ", usage=" + this.f72506f + ", icon='" + this.f72507g + "', name='" + this.f72508h + "', username='" + this.f72509i + "', uiclass='" + this.f72510m + "', process='" + this.f72511n + "', customNotificationLogicClassName='" + this.f72512o + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72504d);
        parcel.writeInt(this.f72505e);
        parcel.writeInt(this.f72506f);
        parcel.writeString(this.f72507g);
        parcel.writeString(this.f72508h);
        parcel.writeString(this.f72509i);
        parcel.writeString(this.f72510m);
        parcel.writeString(this.f72511n);
        parcel.writeString(this.f72512o);
    }
}
