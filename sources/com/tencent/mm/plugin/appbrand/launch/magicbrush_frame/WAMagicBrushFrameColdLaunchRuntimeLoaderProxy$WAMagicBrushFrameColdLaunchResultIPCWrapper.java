package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launch/magicbrush_frame/WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper implements Parcelable {
    public static final Parcelable.Creator<WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper> CREATOR = new r();

    /* renamed from: d */
    public final boolean f79378d;

    /* renamed from: e */
    public final AppBrandSysConfigWC f79379e;

    /* renamed from: f */
    public final String f79380f;

    public WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper(boolean z16, AppBrandSysConfigWC appBrandSysConfigWC, String str) {
        this.f79378d = z16;
        this.f79379e = appBrandSysConfigWC;
        this.f79380f = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper)) {
            return false;
        }
        WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper = (WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper) obj;
        return this.f79378d == wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper.f79378d && kotlin.jvm.internal.o.b(this.f79379e, wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper.f79379e) && kotlin.jvm.internal.o.b(this.f79380f, wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper.f79380f);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f79378d) * 31;
        AppBrandSysConfigWC appBrandSysConfigWC = this.f79379e;
        int iHashCode2 = (iHashCode + (appBrandSysConfigWC == null ? 0 : appBrandSysConfigWC.hashCode())) * 31;
        String str = this.f79380f;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "WAMagicBrushFrameColdLaunchResultIPCWrapper(succeed=" + this.f79378d + ", config=" + this.f79379e + ", exceptionMessage=" + this.f79380f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f79378d ? 1 : 0);
        out.writeParcelable(this.f79379e, i16);
        out.writeString(this.f79380f);
    }

    public /* synthetic */ WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper(boolean z16, AppBrandSysConfigWC appBrandSysConfigWC, String str, int i16, kotlin.jvm.internal.i iVar) {
        this(z16, (i16 & 2) != 0 ? null : appBrandSysConfigWC, (i16 & 4) != 0 ? null : str);
    }
}
