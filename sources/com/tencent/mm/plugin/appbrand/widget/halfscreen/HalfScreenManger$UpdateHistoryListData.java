package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$UpdateHistoryListData", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class HalfScreenManger$UpdateHistoryListData implements Parcelable {
    public static final Parcelable.Creator<HalfScreenManger$UpdateHistoryListData> CREATOR = new o();

    /* renamed from: d */
    public final String f85889d;

    /* renamed from: e */
    public final int f85890e;

    /* renamed from: f */
    public final boolean f85891f;

    /* renamed from: g */
    public final int f85892g;

    /* renamed from: h */
    public final int f85893h;

    /* renamed from: i */
    public final String f85894i;

    /* renamed from: m */
    public final boolean f85895m;

    public HalfScreenManger$UpdateHistoryListData(String username, int i16, boolean z16, int i17, int i18, String str, boolean z17) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f85889d = username;
        this.f85890e = i16;
        this.f85891f = z16;
        this.f85892g = i17;
        this.f85893h = i18;
        this.f85894i = str;
        this.f85895m = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfScreenManger$UpdateHistoryListData)) {
            return false;
        }
        HalfScreenManger$UpdateHistoryListData halfScreenManger$UpdateHistoryListData = (HalfScreenManger$UpdateHistoryListData) obj;
        return kotlin.jvm.internal.o.b(this.f85889d, halfScreenManger$UpdateHistoryListData.f85889d) && this.f85890e == halfScreenManger$UpdateHistoryListData.f85890e && this.f85891f == halfScreenManger$UpdateHistoryListData.f85891f && this.f85892g == halfScreenManger$UpdateHistoryListData.f85892g && this.f85893h == halfScreenManger$UpdateHistoryListData.f85893h && kotlin.jvm.internal.o.b(this.f85894i, halfScreenManger$UpdateHistoryListData.f85894i) && this.f85895m == halfScreenManger$UpdateHistoryListData.f85895m;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f85889d.hashCode() * 31) + Integer.hashCode(this.f85890e)) * 31) + Boolean.hashCode(this.f85891f)) * 31) + Integer.hashCode(this.f85892g)) * 31) + Integer.hashCode(this.f85893h)) * 31;
        String str = this.f85894i;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f85895m);
    }

    public String toString() {
        return "UpdateHistoryListData(username=" + this.f85889d + ", versionType=" + this.f85890e + ", fromBackground=" + this.f85891f + ", reportScene=" + this.f85892g + ", updateReason=" + this.f85893h + ", visitingSessionId=" + this.f85894i + ", isForPreRender=" + this.f85895m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f85889d);
        out.writeInt(this.f85890e);
        out.writeInt(this.f85891f ? 1 : 0);
        out.writeInt(this.f85892g);
        out.writeInt(this.f85893h);
        out.writeString(this.f85894i);
        out.writeInt(this.f85895m ? 1 : 0);
    }
}
