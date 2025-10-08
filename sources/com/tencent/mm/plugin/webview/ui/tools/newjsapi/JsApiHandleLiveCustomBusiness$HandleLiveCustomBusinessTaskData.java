package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/a3", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData implements Parcelable {
    public static final a3 CREATOR = new a3(null);

    /* renamed from: d */
    public final String f175823d;

    /* renamed from: e */
    public final String f175824e;

    public JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData(String str, String str2) {
        this.f175823d = "";
        this.f175824e = "";
        this.f175823d = str == null ? "" : str;
        this.f175824e = str2 == null ? "" : str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f175823d);
        parcel.writeString(this.f175824e);
    }

    public JsApiHandleLiveCustomBusiness$HandleLiveCustomBusinessTaskData(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        this.f175823d = "";
        this.f175824e = "";
        String string = src.readString();
        this.f175823d = string == null ? "" : string;
        String string2 = src.readString();
        this.f175824e = string2 != null ? string2 : "";
    }
}
