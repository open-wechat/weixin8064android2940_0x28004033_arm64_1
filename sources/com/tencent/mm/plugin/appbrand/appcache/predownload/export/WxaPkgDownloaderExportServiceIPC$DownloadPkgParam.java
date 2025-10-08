package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$DownloadPkgParam", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class WxaPkgDownloaderExportServiceIPC$DownloadPkgParam implements Parcelable {
    public static final Parcelable.Creator<WxaPkgDownloaderExportServiceIPC$DownloadPkgParam> CREATOR = new q();

    /* renamed from: d */
    public final String f71363d;

    /* renamed from: e */
    public final int f71364e;

    public WxaPkgDownloaderExportServiceIPC$DownloadPkgParam(String str, int i16) {
        this.f71363d = str;
        this.f71364e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaPkgDownloaderExportServiceIPC$DownloadPkgParam)) {
            return false;
        }
        WxaPkgDownloaderExportServiceIPC$DownloadPkgParam wxaPkgDownloaderExportServiceIPC$DownloadPkgParam = (WxaPkgDownloaderExportServiceIPC$DownloadPkgParam) obj;
        return kotlin.jvm.internal.o.b(this.f71363d, wxaPkgDownloaderExportServiceIPC$DownloadPkgParam.f71363d) && this.f71364e == wxaPkgDownloaderExportServiceIPC$DownloadPkgParam.f71364e;
    }

    public int hashCode() {
        String str = this.f71363d;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f71364e);
    }

    public String toString() {
        return "DownloadPkgParam(appId=" + this.f71363d + ", versionType=" + this.f71364e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f71363d);
        out.writeInt(this.f71364e);
    }
}
