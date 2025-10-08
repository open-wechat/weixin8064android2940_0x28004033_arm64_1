package com.tencent.mm.feature.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zx.e0;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCSingleUserInfo", "Landroid/os/Parcelable;", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class SelectContactEcsActionHandler$IPCSingleUserInfo implements Parcelable {
    public static final Parcelable.Creator<SelectContactEcsActionHandler$IPCSingleUserInfo> CREATOR = new e0();

    /* renamed from: d */
    public final String f62194d;

    /* renamed from: e */
    public final String f62195e;

    /* renamed from: f */
    public final String f62196f;

    public SelectContactEcsActionHandler$IPCSingleUserInfo(String str, String str2, String str3) {
        this.f62194d = str;
        this.f62195e = str2;
        this.f62196f = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectContactEcsActionHandler$IPCSingleUserInfo)) {
            return false;
        }
        SelectContactEcsActionHandler$IPCSingleUserInfo selectContactEcsActionHandler$IPCSingleUserInfo = (SelectContactEcsActionHandler$IPCSingleUserInfo) obj;
        return o.b(this.f62194d, selectContactEcsActionHandler$IPCSingleUserInfo.f62194d) && o.b(this.f62195e, selectContactEcsActionHandler$IPCSingleUserInfo.f62195e) && o.b(this.f62196f, selectContactEcsActionHandler$IPCSingleUserInfo.f62196f);
    }

    public int hashCode() {
        String str = this.f62194d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f62195e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f62196f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "IPCSingleUserInfo(displayName=" + this.f62194d + ", avatarUrl=" + this.f62195e + ", errorMsg=" + this.f62196f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f62194d);
        out.writeString(this.f62195e);
        out.writeString(this.f62196f);
    }
}
