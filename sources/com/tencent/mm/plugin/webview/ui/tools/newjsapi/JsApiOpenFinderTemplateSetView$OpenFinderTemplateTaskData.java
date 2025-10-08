package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/y6", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData implements Parcelable {
    public static final y6 CREATOR = new y6(null);

    /* renamed from: d */
    public long f175834d;

    /* renamed from: e */
    public int f175835e;

    /* renamed from: f */
    public int f175836f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "OpenFinderTemplateTaskData(templateTopicId=" + this.f175834d + ", templateEnterScene=" + this.f175835e + ", finderEntryScene=" + this.f175836f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeLong(this.f175834d);
        parcel.writeInt(this.f175835e);
        parcel.writeInt(this.f175836f);
    }
}
