package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/model/WebViewEventReporter$Companion$IPCWebViewEventData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/model/s3", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class WebViewEventReporter$Companion$IPCWebViewEventData implements Parcelable {
    public static final s3 CREATOR = new s3(null);

    /* renamed from: d */
    public int f172699d;

    /* renamed from: e */
    public String f172700e;

    /* renamed from: f */
    public final String f172701f;

    public WebViewEventReporter$Companion$IPCWebViewEventData(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f172699d = parcel.readInt();
        this.f172700e = parcel.readString();
        this.f172701f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f172699d);
        String str = this.f172700e;
        if (str == null) {
            str = "";
        }
        dest.writeString(str);
        String str2 = this.f172701f;
        dest.writeString(str2 != null ? str2 : "");
    }
}
