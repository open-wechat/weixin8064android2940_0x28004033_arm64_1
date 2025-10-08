package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/v8_snapshot/AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult implements Parcelable {
    public static final Parcelable.Creator<AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult> CREATOR = new b();

    /* renamed from: d */
    public final boolean f85405d;

    /* renamed from: e */
    public final AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult f85406e;

    /* renamed from: f */
    public final AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult f85407f;

    public AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult(boolean z16, AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult, AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult) {
        this.f85405d = z16;
        this.f85406e = androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult;
        this.f85407f = androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f85405d ? 1 : 0);
        AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult = this.f85406e;
        if (androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult.writeToParcel(out, i16);
        }
        AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult = this.f85407f;
        if (androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult.writeToParcel(out, i16);
        }
    }
}
