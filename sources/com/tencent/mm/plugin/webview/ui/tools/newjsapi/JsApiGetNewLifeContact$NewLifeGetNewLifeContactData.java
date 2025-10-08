package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiGetNewLifeContact$NewLifeGetNewLifeContactData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/t1", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiGetNewLifeContact$NewLifeGetNewLifeContactData implements Parcelable {
    public static final t1 CREATOR = new t1(null);

    /* renamed from: d */
    public final String f175819d;

    /* renamed from: e */
    public final String f175820e;

    /* renamed from: f */
    public final String f175821f;

    public JsApiGetNewLifeContact$NewLifeGetNewLifeContactData(String jsonStr, String extInfo, String curUrl) {
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(curUrl, "curUrl");
        this.f175819d = "";
        this.f175820e = "";
        this.f175821f = "";
        this.f175819d = jsonStr;
        this.f175820e = extInfo;
        this.f175821f = curUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f175819d);
        parcel.writeString(this.f175820e);
        parcel.writeString(this.f175821f);
    }

    public JsApiGetNewLifeContact$NewLifeGetNewLifeContactData(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        this.f175819d = "";
        this.f175820e = "";
        this.f175821f = "";
        String string = src.readString();
        this.f175819d = string == null ? "" : string;
        String string2 = src.readString();
        this.f175820e = string2 == null ? "" : string2;
        String string3 = src.readString();
        this.f175821f = string3 != null ? string3 : "";
    }
}
