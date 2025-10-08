package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/appcache/predownload/PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams implements Parcelable {
    public static final Parcelable.Creator<PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams> CREATOR = new e0();

    /* renamed from: d */
    public final String f71330d;

    /* renamed from: e */
    public final int f71331e;

    /* renamed from: f */
    public final String f71332f;

    /* renamed from: g */
    public final String f71333g;

    /* renamed from: h */
    public final String f71334h;

    public PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(String str, int i16, String str2, String str3, String str4) {
        this.f71330d = str;
        this.f71331e = i16;
        this.f71332f = str2;
        this.f71333g = str3;
        this.f71334h = str4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams)) {
            return false;
        }
        PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams preDownloadServiceExportAnyProcess$PreDownloadInvokeParams = (PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams) obj;
        return kotlin.jvm.internal.o.b(this.f71330d, preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71330d) && this.f71331e == preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71331e && kotlin.jvm.internal.o.b(this.f71332f, preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71332f) && kotlin.jvm.internal.o.b(this.f71333g, preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71333g) && kotlin.jvm.internal.o.b(this.f71334h, preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71334h);
    }

    public int hashCode() {
        String str = this.f71330d;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f71331e)) * 31;
        String str2 = this.f71332f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f71333g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f71334h;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PreDownloadInvokeParams(username=" + this.f71330d + ", scene=" + this.f71331e + ", appId=" + this.f71332f + ", path=" + this.f71333g + ", preferModuleName=" + this.f71334h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f71330d);
        out.writeInt(this.f71331e);
        out.writeString(this.f71332f);
        out.writeString(this.f71333g);
        out.writeString(this.f71334h);
    }

    public /* synthetic */ PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(String str, int i16, String str2, String str3, String str4, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 4) != 0 ? null : str2, (i17 & 8) != 0 ? null : str3, (i17 & 16) != 0 ? null : str4);
    }
}
