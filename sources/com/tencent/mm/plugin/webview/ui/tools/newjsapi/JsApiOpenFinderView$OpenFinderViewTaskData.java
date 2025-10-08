package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderView$OpenFinderViewTaskData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/h7", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiOpenFinderView$OpenFinderViewTaskData implements Parcelable {
    public static final h7 CREATOR = new h7(null);

    /* renamed from: d */
    public final String f175838d;

    /* renamed from: e */
    public final String f175839e;

    /* renamed from: f */
    public final String f175840f;

    /* renamed from: g */
    public final String f175841g;

    public JsApiOpenFinderView$OpenFinderViewTaskData(String extInfo, String curUrl, String lastGMsgId, String keepAliveToken) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(curUrl, "curUrl");
        kotlin.jvm.internal.o.g(lastGMsgId, "lastGMsgId");
        kotlin.jvm.internal.o.g(keepAliveToken, "keepAliveToken");
        this.f175838d = "";
        this.f175839e = "";
        this.f175840f = "";
        this.f175841g = "";
        this.f175838d = extInfo;
        this.f175839e = curUrl;
        this.f175840f = lastGMsgId;
        this.f175841g = keepAliveToken;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f175838d);
        parcel.writeString(this.f175839e);
        parcel.writeString(this.f175840f);
        parcel.writeString(this.f175841g);
    }

    public JsApiOpenFinderView$OpenFinderViewTaskData(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        this.f175838d = "";
        this.f175839e = "";
        this.f175840f = "";
        this.f175841g = "";
        String string = src.readString();
        this.f175838d = string == null ? "" : string;
        String string2 = src.readString();
        this.f175839e = string2 == null ? "" : string2;
        String string3 = src.readString();
        this.f175840f = string3 == null ? "" : string3;
        String string4 = src.readString();
        this.f175841g = string4 != null ? string4 : "";
    }
}
