package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult implements Parcelable {
    public static final Parcelable.Creator<RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult> CREATOR = new ie();

    /* renamed from: d */
    public final boolean f70553d;

    /* renamed from: e */
    public final AppBrandInitConfigWC f70554e;

    /* renamed from: f */
    public final AppBrandStatObject f70555f;

    public RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult(boolean z16, AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        this.f70553d = z16;
        this.f70554e = appBrandInitConfigWC;
        this.f70555f = appBrandStatObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult)) {
            return false;
        }
        RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult = (RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult) obj;
        return this.f70553d == runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult.f70553d && kotlin.jvm.internal.o.b(this.f70554e, runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult.f70554e) && kotlin.jvm.internal.o.b(this.f70555f, runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult.f70555f);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f70553d) * 31;
        AppBrandInitConfigWC appBrandInitConfigWC = this.f70554e;
        int iHashCode2 = (iHashCode + (appBrandInitConfigWC == null ? 0 : appBrandInitConfigWC.hashCode())) * 31;
        AppBrandStatObject appBrandStatObject = this.f70555f;
        return iHashCode2 + (appBrandStatObject != null ? appBrandStatObject.hashCode() : 0);
    }

    public String toString() {
        return "MigrateRestartPreLaunchResult(succeed=" + this.f70553d + ", config=" + this.f70554e + ", stat=" + this.f70555f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f70553d ? 1 : 0);
        out.writeParcelable(this.f70554e, i16);
        out.writeParcelable(this.f70555f, i16);
    }
}
