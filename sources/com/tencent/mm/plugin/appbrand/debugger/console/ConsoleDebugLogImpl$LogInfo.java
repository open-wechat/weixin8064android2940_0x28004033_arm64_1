package com.tencent.mm.plugin.appbrand.debugger.console;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/debugger/console/ConsoleDebugLogImpl$LogInfo", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
final class ConsoleDebugLogImpl$LogInfo implements Parcelable {
    public static final Parcelable.Creator<ConsoleDebugLogImpl$LogInfo> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final int f73216d;

    /* renamed from: e, reason: collision with root package name */
    public final String f73217e;

    /* renamed from: f, reason: collision with root package name */
    public final int f73218f;

    public ConsoleDebugLogImpl$LogInfo(int i16, String logLine) {
        kotlin.jvm.internal.o.g(logLine, "logLine");
        this.f73216d = i16;
        this.f73217e = logLine;
        this.f73218f = (logLine.length() * 2) + 4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "LogInfo(priority=" + this.f73216d + ", logLine='" + this.f73217e + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f73216d);
        out.writeString(this.f73217e);
    }
}
