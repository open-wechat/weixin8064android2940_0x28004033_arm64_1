package com.tencent.mm.plugin.appbrand.shortlink;

import ac1.i0;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/shortlink/WxaShortLinkRiskManager$UploadResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class WxaShortLinkRiskManager$UploadResult implements Parcelable {
    public static final Parcelable.Creator<WxaShortLinkRiskManager$UploadResult> CREATOR = new i0();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f83677d;

    /* renamed from: e, reason: collision with root package name */
    public final String f83678e;

    public WxaShortLinkRiskManager$UploadResult(boolean z16, String fileUrl) {
        o.g(fileUrl, "fileUrl");
        this.f83677d = z16;
        this.f83678e = fileUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaShortLinkRiskManager$UploadResult)) {
            return false;
        }
        WxaShortLinkRiskManager$UploadResult wxaShortLinkRiskManager$UploadResult = (WxaShortLinkRiskManager$UploadResult) obj;
        return this.f83677d == wxaShortLinkRiskManager$UploadResult.f83677d && o.b(this.f83678e, wxaShortLinkRiskManager$UploadResult.f83678e);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f83677d) * 31) + this.f83678e.hashCode();
    }

    public String toString() {
        return "UploadResult(ret=" + this.f83677d + ", fileUrl=" + this.f83678e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f83677d ? 1 : 0);
        out.writeString(this.f83678e);
    }

    public /* synthetic */ WxaShortLinkRiskManager$UploadResult(boolean z16, String str, int i16, i iVar) {
        this(z16, (i16 & 2) != 0 ? "" : str);
    }
}
