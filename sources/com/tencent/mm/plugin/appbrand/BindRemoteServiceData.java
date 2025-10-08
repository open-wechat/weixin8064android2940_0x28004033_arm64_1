package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/BindRemoteServiceData;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class BindRemoteServiceData implements Parcelable {
    public static final Parcelable.Creator<BindRemoteServiceData> CREATOR = new u9();

    /* renamed from: d */
    public final AppBrandInitConfigWC f70540d;

    /* renamed from: e */
    public final AppBrandStatObject f70541e;

    /* renamed from: f */
    public final int f70542f;

    public BindRemoteServiceData(AppBrandInitConfigWC initConfig, AppBrandStatObject stat, int i16) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        kotlin.jvm.internal.o.g(stat, "stat");
        this.f70540d = initConfig;
        this.f70541e = stat;
        this.f70542f = i16;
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
        return kotlin.jvm.internal.o.b(this.f70540d, bindRemoteServiceData.f70540d) && kotlin.jvm.internal.o.b(this.f70541e, bindRemoteServiceData.f70541e) && this.f70542f == bindRemoteServiceData.f70542f;
    }

    public int hashCode() {
        return (((this.f70540d.hashCode() * 31) + this.f70541e.hashCode()) * 31) + Integer.hashCode(this.f70542f);
    }

    public String toString() {
        return "BindRemoteServiceData(initConfig=" + this.f70540d + ", stat=" + this.f70541e + ", loaderId=" + this.f70542f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeParcelable(this.f70540d, i16);
        out.writeParcelable(this.f70541e, i16);
        out.writeInt(this.f70542f);
    }
}
