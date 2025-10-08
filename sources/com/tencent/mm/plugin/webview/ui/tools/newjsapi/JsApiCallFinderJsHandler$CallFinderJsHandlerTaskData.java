package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/h", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData implements Parcelable {
    public static final h CREATOR = new h(null);

    /* renamed from: d */
    public final String f175816d;

    public JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData(String extInfo) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f175816d = "";
        this.f175816d = extInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f175816d);
    }

    public JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        this.f175816d = "";
        String string = src.readString();
        this.f175816d = string != null ? string : "";
    }
}
