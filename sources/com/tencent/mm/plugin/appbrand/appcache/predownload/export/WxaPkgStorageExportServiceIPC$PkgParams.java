package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgStorageExportServiceIPC$PkgParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final /* data */ class WxaPkgStorageExportServiceIPC$PkgParams implements Parcelable {
    public static final Parcelable.Creator<WxaPkgStorageExportServiceIPC$PkgParams> CREATOR = new q0();

    /* renamed from: d */
    public final String f71373d;

    /* renamed from: e */
    public final int f71374e;

    /* renamed from: f */
    public final int f71375f;

    /* renamed from: g */
    public final String f71376g;

    public WxaPkgStorageExportServiceIPC$PkgParams(String appId, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f71373d = appId;
        this.f71374e = i16;
        this.f71375f = i17;
        this.f71376g = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaPkgStorageExportServiceIPC$PkgParams)) {
            return false;
        }
        WxaPkgStorageExportServiceIPC$PkgParams wxaPkgStorageExportServiceIPC$PkgParams = (WxaPkgStorageExportServiceIPC$PkgParams) obj;
        return kotlin.jvm.internal.o.b(this.f71373d, wxaPkgStorageExportServiceIPC$PkgParams.f71373d) && this.f71374e == wxaPkgStorageExportServiceIPC$PkgParams.f71374e && this.f71375f == wxaPkgStorageExportServiceIPC$PkgParams.f71375f && kotlin.jvm.internal.o.b(this.f71376g, wxaPkgStorageExportServiceIPC$PkgParams.f71376g);
    }

    public int hashCode() {
        int iHashCode = ((((this.f71373d.hashCode() * 31) + Integer.hashCode(this.f71374e)) * 31) + Integer.hashCode(this.f71375f)) * 31;
        String str = this.f71376g;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PkgParams(appId=" + this.f71373d + ", versionType=" + this.f71374e + ", version=" + this.f71375f + ", filePath=" + this.f71376g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f71373d);
        out.writeInt(this.f71374e);
        out.writeInt(this.f71375f);
        out.writeString(this.f71376g);
    }

    public /* synthetic */ WxaPkgStorageExportServiceIPC$PkgParams(String str, int i16, int i17, String str2, int i18, kotlin.jvm.internal.i iVar) {
        this(str, (i18 & 2) != 0 ? 0 : i16, (i18 & 4) != 0 ? 0 : i17, (i18 & 8) != 0 ? null : str2);
    }
}
