package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderLiveIncome$OpenFinderLiveIncomeData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/d6", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiOpenFinderLiveIncome$OpenFinderLiveIncomeData implements Parcelable {
    public static final d6 CREATOR = new d6(null);

    /* renamed from: d */
    public final String f175830d;

    public JsApiOpenFinderLiveIncome$OpenFinderLiveIncomeData(String extInfo) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f175830d = "";
        this.f175830d = extInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f175830d);
    }

    public JsApiOpenFinderLiveIncome$OpenFinderLiveIncomeData(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        this.f175830d = "";
        String string = src.readString();
        this.f175830d = string != null ? string : "";
    }
}
