package com.tencent.mm.plugin.appbrand.screenshot;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/screenshot/RecordScreenshotTakeReactor$ScreenshotMoveInfo", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RecordScreenshotTakeReactor$ScreenshotMoveInfo implements Parcelable {
    public static final Parcelable.Creator<RecordScreenshotTakeReactor$ScreenshotMoveInfo> CREATOR = new l0();

    /* renamed from: d */
    public final String f83369d;

    /* renamed from: e */
    public final String f83370e;

    public RecordScreenshotTakeReactor$ScreenshotMoveInfo(String fromPath, String toPath) {
        kotlin.jvm.internal.o.g(fromPath, "fromPath");
        kotlin.jvm.internal.o.g(toPath, "toPath");
        this.f83369d = fromPath;
        this.f83370e = toPath;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ScreenshotMoveInfo(fromPath='" + this.f83369d + "', toPath='" + this.f83370e + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f83369d);
        out.writeString(this.f83370e);
    }
}
