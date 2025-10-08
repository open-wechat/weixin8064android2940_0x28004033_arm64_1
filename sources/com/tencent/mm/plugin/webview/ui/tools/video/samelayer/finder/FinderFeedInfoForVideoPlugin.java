package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/FinderFeedInfoForVideoPlugin;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/a", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderFeedInfoForVideoPlugin implements Parcelable {
    public static final a CREATOR = new a(null);

    /* renamed from: d */
    public String f176787d = "";

    /* renamed from: e */
    public boolean f176788e;

    /* renamed from: f */
    public boolean f176789f;

    /* renamed from: g */
    public int f176790g;

    /* renamed from: h */
    public int f176791h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String str = String.format("FinderFeedInfoForVideoPlugin{id: " + this.f176787d + ", isLike: " + this.f176788e + ", isFav: " + this.f176789f + ", likeCount: " + this.f176790g + ", favCount: " + this.f176791h + '}', Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f176787d);
        parcel.writeByte(this.f176788e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f176789f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f176790g);
        parcel.writeInt(this.f176791h);
    }
}
