package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs implements Parcelable {
    public static final Parcelable.Creator<RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs> CREATOR = new he();

    /* renamed from: d */
    public final String f70551d;

    /* renamed from: e */
    public final String f70552e;

    public RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs(String sourceInstanceId, String targetAppId) {
        kotlin.jvm.internal.o.g(sourceInstanceId, "sourceInstanceId");
        kotlin.jvm.internal.o.g(targetAppId, "targetAppId");
        this.f70551d = sourceInstanceId;
        this.f70552e = targetAppId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs)) {
            return false;
        }
        RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs runtimeMigrateRestartHelper$MigrateRestartPreLaunchArgs = (RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs) obj;
        return kotlin.jvm.internal.o.b(this.f70551d, runtimeMigrateRestartHelper$MigrateRestartPreLaunchArgs.f70551d) && kotlin.jvm.internal.o.b(this.f70552e, runtimeMigrateRestartHelper$MigrateRestartPreLaunchArgs.f70552e);
    }

    public int hashCode() {
        return (this.f70551d.hashCode() * 31) + this.f70552e.hashCode();
    }

    public String toString() {
        return "MigrateRestartPreLaunchArgs(sourceInstanceId=" + this.f70551d + ", targetAppId=" + this.f70552e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f70551d);
        out.writeString(this.f70552e);
    }
}
