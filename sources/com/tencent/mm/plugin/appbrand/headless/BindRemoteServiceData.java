package com.tencent.mm.plugin.appbrand.headless;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/headless/BindRemoteServiceData;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class BindRemoteServiceData implements Parcelable {
    public static final Parcelable.Creator<BindRemoteServiceData> CREATOR = new k();

    /* renamed from: d */
    public final AppBrandInitConfigWC f73847d;

    /* renamed from: e */
    public final AppBrandStatObject f73848e;

    /* renamed from: f */
    public final int f73849f;

    public BindRemoteServiceData(AppBrandInitConfigWC initConfig, AppBrandStatObject stat, int i16) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        kotlin.jvm.internal.o.g(stat, "stat");
        this.f73847d = initConfig;
        this.f73848e = stat;
        this.f73849f = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindRemoteServiceData)) {
            return false;
        }
        BindRemoteServiceData bindRemoteServiceData = (BindRemoteServiceData) obj;
        return kotlin.jvm.internal.o.b(this.f73847d, bindRemoteServiceData.f73847d) && kotlin.jvm.internal.o.b(this.f73848e, bindRemoteServiceData.f73848e) && this.f73849f == bindRemoteServiceData.f73849f;
    }

    public int hashCode() {
        return (((this.f73847d.hashCode() * 31) + this.f73848e.hashCode()) * 31) + Integer.hashCode(this.f73849f);
    }

    public String toString() {
        return "BindRemoteServiceData(initConfig=" + this.f73847d + ", stat=" + this.f73848e + ", requestId=" + this.f73849f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeParcelable(this.f73847d, i16);
        out.writeParcelable(this.f73848e, i16);
        out.writeInt(this.f73849f);
    }
}
