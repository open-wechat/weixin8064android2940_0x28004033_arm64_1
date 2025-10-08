package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/v8_snapshot/AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult implements Parcelable {
    public static final Parcelable.Creator<AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult> CREATOR = new a();

    /* renamed from: d */
    public final int f85403d;

    /* renamed from: e */
    public final String f85404e;

    public AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f85403d = i16;
        this.f85404e = errMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f85403d);
        out.writeString(this.f85404e);
    }
}
