package com.tencent.mm.minigame;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/minigame/AppBrandProcessWVARunningNotifyTask$Args", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final /* data */ class AppBrandProcessWVARunningNotifyTask$Args implements Parcelable {
    public static final Parcelable.Creator<AppBrandProcessWVARunningNotifyTask$Args> CREATOR = new a();

    /* renamed from: d */
    public final String f64978d;

    public AppBrandProcessWVARunningNotifyTask$Args(String processName) {
        kotlin.jvm.internal.o.g(processName, "processName");
        this.f64978d = processName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AppBrandProcessWVARunningNotifyTask$Args) && kotlin.jvm.internal.o.b(this.f64978d, ((AppBrandProcessWVARunningNotifyTask$Args) obj).f64978d);
    }

    public int hashCode() {
        return this.f64978d.hashCode();
    }

    public String toString() {
        return "Args(processName=" + this.f64978d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f64978d);
    }
}
