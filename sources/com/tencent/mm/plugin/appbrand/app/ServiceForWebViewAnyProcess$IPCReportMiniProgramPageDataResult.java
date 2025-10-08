package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/app/ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult implements Parcelable {
    public static final Parcelable.Creator<ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult> CREATOR = new k8();

    /* renamed from: d, reason: collision with root package name */
    public final int f70651d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f70652e;

    /* renamed from: f, reason: collision with root package name */
    public final String f70653f;

    public ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult(int i16, boolean z16, String str) {
        this.f70651d = i16;
        this.f70652e = z16;
        this.f70653f = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult)) {
            return false;
        }
        ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult = (ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult) obj;
        return this.f70651d == serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult.f70651d && this.f70652e == serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult.f70652e && kotlin.jvm.internal.o.b(this.f70653f, serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult.f70653f);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f70651d) * 31) + Boolean.hashCode(this.f70652e)) * 31;
        String str = this.f70653f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "IPCReportMiniProgramPageDataResult(reportId=" + this.f70651d + ", isSucceed=" + this.f70652e + ", errMsg=" + this.f70653f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f70651d);
        out.writeInt(this.f70652e ? 1 : 0);
        out.writeString(this.f70653f);
    }
}
