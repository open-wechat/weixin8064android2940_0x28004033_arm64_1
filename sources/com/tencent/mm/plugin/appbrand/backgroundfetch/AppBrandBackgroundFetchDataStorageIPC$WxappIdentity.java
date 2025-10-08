package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes8.dex */
class AppBrandBackgroundFetchDataStorageIPC$WxappIdentity implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundFetchDataStorageIPC$WxappIdentity> CREATOR = new q();

    /* renamed from: d */
    public final String f72368d;

    /* renamed from: e */
    public final int f72369e;

    public AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(String str, int i16) {
        this.f72368d = str;
        this.f72369e = i16;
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
        AppBrandBackgroundFetchDataStorageIPC$WxappIdentity appBrandBackgroundFetchDataStorageIPC$WxappIdentity = (AppBrandBackgroundFetchDataStorageIPC$WxappIdentity) obj;
        return this.f72369e == appBrandBackgroundFetchDataStorageIPC$WxappIdentity.f72369e && Objects.equals(this.f72368d, appBrandBackgroundFetchDataStorageIPC$WxappIdentity.f72368d);
    }

    public int hashCode() {
        return Objects.hash(this.f72368d, Integer.valueOf(this.f72369e));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72368d);
        parcel.writeInt(this.f72369e);
    }

    public AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(Parcel parcel) {
        this.f72368d = parcel.readString();
        this.f72369e = parcel.readInt();
    }
}
