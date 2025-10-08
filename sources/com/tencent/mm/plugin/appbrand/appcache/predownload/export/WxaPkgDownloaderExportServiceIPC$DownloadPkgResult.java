package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$DownloadPkgResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class WxaPkgDownloaderExportServiceIPC$DownloadPkgResult implements Parcelable {
    public static final Parcelable.Creator<WxaPkgDownloaderExportServiceIPC$DownloadPkgResult> CREATOR = new r();

    /* renamed from: d */
    public final boolean f71365d;

    /* renamed from: e */
    public final ContentValues f71366e;

    /* renamed from: f */
    public final String f71367f;

    /* renamed from: g */
    public final int f71368g;

    /* renamed from: h */
    public final String f71369h;

    public WxaPkgDownloaderExportServiceIPC$DownloadPkgResult(boolean z16, ContentValues contentValues, String str, int i16, String str2) {
        this.f71365d = z16;
        this.f71366e = contentValues;
        this.f71367f = str;
        this.f71368g = i16;
        this.f71369h = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaPkgDownloaderExportServiceIPC$DownloadPkgResult)) {
            return false;
        }
        WxaPkgDownloaderExportServiceIPC$DownloadPkgResult wxaPkgDownloaderExportServiceIPC$DownloadPkgResult = (WxaPkgDownloaderExportServiceIPC$DownloadPkgResult) obj;
        return this.f71365d == wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71365d && kotlin.jvm.internal.o.b(this.f71366e, wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71366e) && kotlin.jvm.internal.o.b(this.f71367f, wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71367f) && this.f71368g == wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71368g && kotlin.jvm.internal.o.b(this.f71369h, wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71369h);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f71365d) * 31;
        ContentValues contentValues = this.f71366e;
        int iHashCode2 = (iHashCode + (contentValues == null ? 0 : contentValues.hashCode())) * 31;
        String str = this.f71367f;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f71368g)) * 31;
        String str2 = this.f71369h;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DownloadPkgResult(isSuccess=" + this.f71365d + ", recordContentValues=" + this.f71366e + ", filePath=" + this.f71367f + ", errCode=" + this.f71368g + ", errMsg=" + this.f71369h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f71365d ? 1 : 0);
        out.writeParcelable(this.f71366e, i16);
        out.writeString(this.f71367f);
        out.writeInt(this.f71368g);
        out.writeString(this.f71369h);
    }

    public /* synthetic */ WxaPkgDownloaderExportServiceIPC$DownloadPkgResult(boolean z16, ContentValues contentValues, String str, int i16, String str2, int i17, kotlin.jvm.internal.i iVar) {
        this(z16, (i17 & 2) != 0 ? null : contentValues, (i17 & 4) != 0 ? null : str, (i17 & 8) != 0 ? -1 : i16, (i17 & 16) != 0 ? null : str2);
    }
}
