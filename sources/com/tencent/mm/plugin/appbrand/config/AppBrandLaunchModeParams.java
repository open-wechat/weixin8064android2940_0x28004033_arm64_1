package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.i0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/AppBrandLaunchModeParams;", "Landroid/os/Parcelable;", "data-model_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class AppBrandLaunchModeParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandLaunchModeParams> CREATOR = new i0();

    /* renamed from: d */
    public final String f72893d;

    public AppBrandLaunchModeParams(String chatToolMode) {
        kotlin.jvm.internal.o.g(chatToolMode, "chatToolMode");
        this.f72893d = chatToolMode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AppBrandLaunchModeParams) && kotlin.jvm.internal.o.b(this.f72893d, ((AppBrandLaunchModeParams) obj).f72893d);
    }

    public int hashCode() {
        return this.f72893d.hashCode();
    }

    public String toString() {
        return "AppBrandLaunchModeParams(chatToolMode=" + this.f72893d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f72893d);
    }
}
