package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/IPCUpdateStateNotifier$UpdateStateArgsParcelized", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class IPCUpdateStateNotifier$UpdateStateArgsParcelized implements Parcelable {
    public static final Parcelable.Creator<IPCUpdateStateNotifier$UpdateStateArgsParcelized> CREATOR = new k7();

    /* renamed from: d */
    public final String f79563d;

    /* renamed from: e */
    public final int f79564e;

    /* renamed from: f */
    public final String f79565f;

    /* renamed from: g */
    public final b71.j f79566g;

    /* renamed from: h */
    public final String f79567h;

    /* renamed from: i */
    public final String f79568i;

    /* renamed from: m */
    public final WxaPkgWrappingInfo f79569m;

    public IPCUpdateStateNotifier$UpdateStateArgsParcelized(String appId, int i16, String str, b71.j state, String str2, String str3, WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(state, "state");
        this.f79563d = appId;
        this.f79564e = i16;
        this.f79565f = str;
        this.f79566g = state;
        this.f79567h = str2;
        this.f79568i = str3;
        this.f79569m = wxaPkgWrappingInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPCUpdateStateNotifier$UpdateStateArgsParcelized)) {
            return false;
        }
        IPCUpdateStateNotifier$UpdateStateArgsParcelized iPCUpdateStateNotifier$UpdateStateArgsParcelized = (IPCUpdateStateNotifier$UpdateStateArgsParcelized) obj;
        return kotlin.jvm.internal.o.b(this.f79563d, iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79563d) && this.f79564e == iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79564e && kotlin.jvm.internal.o.b(this.f79565f, iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79565f) && this.f79566g == iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79566g && kotlin.jvm.internal.o.b(this.f79567h, iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79567h) && kotlin.jvm.internal.o.b(this.f79568i, iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79568i) && kotlin.jvm.internal.o.b(this.f79569m, iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79569m);
    }

    public int hashCode() {
        int iHashCode = ((this.f79563d.hashCode() * 31) + Integer.hashCode(this.f79564e)) * 31;
        String str = this.f79565f;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f79566g.hashCode()) * 31;
        String str2 = this.f79567h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f79568i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f79569m;
        return iHashCode4 + (wxaPkgWrappingInfo != null ? wxaPkgWrappingInfo.hashCode() : 0);
    }

    public String toString() {
        return "UpdateStateArgsParcelized(appId=" + this.f79563d + ", intVersion=" + this.f79564e + ", stringVersion=" + this.f79565f + ", state=" + this.f79566g + ", passThroughInfo=" + this.f79567h + ", stablePassThroughInfo=" + this.f79568i + ", appPkgHolder=" + this.f79569m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f79563d);
        out.writeInt(this.f79564e);
        out.writeString(this.f79565f);
        b71.j jVar = this.f79566g;
        out.writeInt(jVar != null ? jVar.ordinal() : -1);
        out.writeString(this.f79567h);
        out.writeString(this.f79568i);
        out.writeParcelable(this.f79569m, i16);
    }
}
