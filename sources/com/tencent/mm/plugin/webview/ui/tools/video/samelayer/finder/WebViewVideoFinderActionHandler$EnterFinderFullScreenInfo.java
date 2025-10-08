package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import wq4.st2;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/e", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo implements Parcelable {
    public static final e CREATOR = new e(null);

    /* renamed from: d */
    public st2 f176792d;

    /* renamed from: e */
    public String f176793e = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        st2 st2Var = this.f176792d;
        if (st2Var != null) {
            try {
                kotlin.jvm.internal.o.d(st2Var);
                byte[] byteArray = st2Var.toByteArray();
                parcel.writeInt(byteArray.length);
                parcel.writeByteArray(byteArray);
            } catch (Exception unused) {
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.f176793e);
    }
}
