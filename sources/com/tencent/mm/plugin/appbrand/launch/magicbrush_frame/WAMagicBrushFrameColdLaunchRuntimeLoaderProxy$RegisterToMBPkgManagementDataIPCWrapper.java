package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launch/magicbrush_frame/WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper implements Parcelable {
    public static final Parcelable.Creator<WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper> CREATOR = new q();

    /* renamed from: d */
    public final String f79374d;

    /* renamed from: e */
    public final String f79375e;

    /* renamed from: f */
    public final MBFramePkgManagementFsIPCInitArgs f79376f;

    /* renamed from: g */
    public final WxaPkgWrappingInfo f79377g;

    public WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper(String bizInstance, String appId, MBFramePkgManagementFsIPCInitArgs initArgs, WxaPkgWrappingInfo pkgWrappingInfo) {
        kotlin.jvm.internal.o.g(bizInstance, "bizInstance");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(initArgs, "initArgs");
        kotlin.jvm.internal.o.g(pkgWrappingInfo, "pkgWrappingInfo");
        this.f79374d = bizInstance;
        this.f79375e = appId;
        this.f79376f = initArgs;
        this.f79377g = pkgWrappingInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper)) {
            return false;
        }
        WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper = (WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper) obj;
        return kotlin.jvm.internal.o.b(this.f79374d, wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper.f79374d) && kotlin.jvm.internal.o.b(this.f79375e, wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper.f79375e) && kotlin.jvm.internal.o.b(this.f79376f, wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper.f79376f) && kotlin.jvm.internal.o.b(this.f79377g, wAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper.f79377g);
    }

    public int hashCode() {
        return (((((this.f79374d.hashCode() * 31) + this.f79375e.hashCode()) * 31) + this.f79376f.hashCode()) * 31) + this.f79377g.hashCode();
    }

    public String toString() {
        return "RegisterToMBPkgManagementDataIPCWrapper(bizInstance=" + this.f79374d + ", appId=" + this.f79375e + ", initArgs=" + this.f79376f + ", pkgWrappingInfo=" + this.f79377g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f79374d);
        out.writeString(this.f79375e);
        this.f79376f.writeToParcel(out, i16);
        out.writeParcelable(this.f79377g, i16);
    }
}
