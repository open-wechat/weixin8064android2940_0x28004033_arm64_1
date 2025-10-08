package com.tencent.mm.plugin.appbrand.launching.report;

import android.os.Parcel;
import android.os.Parcelable;
import k91.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/report/AppBrandRuntimeReloadReportBundle;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandRuntimeReloadReportBundle implements Parcelable {
    public static final Parcelable.Creator<AppBrandRuntimeReloadReportBundle> CREATOR = new c();

    /* renamed from: d */
    public final String f80272d;

    /* renamed from: e */
    public final String f80273e;

    public AppBrandRuntimeReloadReportBundle(String refererInstanceId, String str) {
        o.g(refererInstanceId, "refererInstanceId");
        this.f80272d = refererInstanceId;
        this.f80273e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandRuntimeReloadReportBundle)) {
            return false;
        }
        AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle = (AppBrandRuntimeReloadReportBundle) obj;
        return o.b(this.f80272d, appBrandRuntimeReloadReportBundle.f80272d) && o.b(this.f80273e, appBrandRuntimeReloadReportBundle.f80273e);
    }

    public int hashCode() {
        int iHashCode = this.f80272d.hashCode() * 31;
        String str = this.f80273e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AppBrandRuntimeReloadReportBundle(refererInstanceId=" + this.f80272d + ", reloadReason=" + this.f80273e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f80272d);
        out.writeString(this.f80273e);
    }
}
