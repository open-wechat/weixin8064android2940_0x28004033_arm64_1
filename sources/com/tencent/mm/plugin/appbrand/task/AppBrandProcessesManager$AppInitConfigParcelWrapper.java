package com.tencent.mm.plugin.appbrand.task;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/task/AppBrandProcessesManager$AppInitConfigParcelWrapper", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandProcessesManager$AppInitConfigParcelWrapper implements Parcelable {
    public static final Parcelable.Creator<AppBrandProcessesManager$AppInitConfigParcelWrapper> CREATOR = new d0();

    /* renamed from: d */
    public final AppBrandInitConfigWC f83789d;

    /* renamed from: e */
    public final AppBrandStatObject f83790e;

    public AppBrandProcessesManager$AppInitConfigParcelWrapper(AppBrandInitConfigWC initConfig, AppBrandStatObject stat) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        kotlin.jvm.internal.o.g(stat, "stat");
        this.f83789d = initConfig;
        this.f83790e = stat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandProcessesManager$AppInitConfigParcelWrapper)) {
            return false;
        }
        AppBrandProcessesManager$AppInitConfigParcelWrapper appBrandProcessesManager$AppInitConfigParcelWrapper = (AppBrandProcessesManager$AppInitConfigParcelWrapper) obj;
        return kotlin.jvm.internal.o.b(this.f83789d, appBrandProcessesManager$AppInitConfigParcelWrapper.f83789d) && kotlin.jvm.internal.o.b(this.f83790e, appBrandProcessesManager$AppInitConfigParcelWrapper.f83790e);
    }

    public int hashCode() {
        return (this.f83789d.hashCode() * 31) + this.f83790e.hashCode();
    }

    public String toString() {
        return "AppInitConfigParcelWrapper(initConfig=" + this.f83789d + ", stat=" + this.f83790e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeParcelable(this.f83789d, i16);
        out.writeParcelable(this.f83790e, i16);
    }
}
