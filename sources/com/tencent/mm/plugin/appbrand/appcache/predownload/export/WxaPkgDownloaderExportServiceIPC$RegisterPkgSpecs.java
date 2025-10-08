package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs implements Parcelable {
    public static final Parcelable.Creator<WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs> CREATOR = new s();

    /* renamed from: d */
    public final String f71370d;

    /* renamed from: e */
    public final String f71371e;

    /* renamed from: f */
    public final int f71372f;

    public WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs(String username, String appId, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f71370d = username;
        this.f71371e = appId;
        this.f71372f = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs)) {
            return false;
        }
        WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs = (WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs) obj;
        return kotlin.jvm.internal.o.b(this.f71370d, wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs.f71370d) && kotlin.jvm.internal.o.b(this.f71371e, wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs.f71371e) && this.f71372f == wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs.f71372f;
    }

    public int hashCode() {
        return (((this.f71370d.hashCode() * 31) + this.f71371e.hashCode()) * 31) + Integer.hashCode(this.f71372f);
    }

    public String toString() {
        return "RegisterPkgSpecs(username=" + this.f71370d + ", appId=" + this.f71371e + ", scene=" + this.f71372f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f71370d);
        out.writeString(this.f71371e);
        out.writeInt(this.f71372f);
    }
}
