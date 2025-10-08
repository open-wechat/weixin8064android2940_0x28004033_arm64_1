package com.tencent.mm.plugin.webview.ui.tools.newjsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nk4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/finder/OpenFinderViewTaskData;", "Landroid/os/Parcelable;", "CREATOR", "nk4/c", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class OpenFinderViewTaskData implements Parcelable {
    public static final c CREATOR = new c(null);

    /* renamed from: d */
    public final String f175981d;

    public OpenFinderViewTaskData(Parcel src) {
        o.g(src, "src");
        this.f175981d = "";
        String string = src.readString();
        this.f175981d = string != null ? string : "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f175981d);
    }
}
