package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import hc1.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/task/ipc/AppBrandProcessSuicideNotifyTask$Args", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class AppBrandProcessSuicideNotifyTask$Args implements Parcelable {
    public static final Parcelable.Creator<AppBrandProcessSuicideNotifyTask$Args> CREATOR = new m();

    /* renamed from: d */
    public final String f83848d;

    /* renamed from: e */
    public final long f83849e;

    /* renamed from: f */
    public final int f83850f;

    public AppBrandProcessSuicideNotifyTask$Args(String processName, long j16, int i16) {
        o.g(processName, "processName");
        this.f83848d = processName;
        this.f83849e = j16;
        this.f83850f = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandProcessSuicideNotifyTask$Args)) {
            return false;
        }
        AppBrandProcessSuicideNotifyTask$Args appBrandProcessSuicideNotifyTask$Args = (AppBrandProcessSuicideNotifyTask$Args) obj;
        return o.b(this.f83848d, appBrandProcessSuicideNotifyTask$Args.f83848d) && this.f83849e == appBrandProcessSuicideNotifyTask$Args.f83849e && this.f83850f == appBrandProcessSuicideNotifyTask$Args.f83850f;
    }

    public int hashCode() {
        return (((this.f83848d.hashCode() * 31) + Long.hashCode(this.f83849e)) * 31) + Integer.hashCode(this.f83850f);
    }

    public String toString() {
        return "Args(processName=" + this.f83848d + ", invokeTimestampMs=" + this.f83849e + ", reportKey=" + this.f83850f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83848d);
        out.writeLong(this.f83849e);
        out.writeInt(this.f83850f);
    }
}
