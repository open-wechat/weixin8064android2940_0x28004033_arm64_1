package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult(parcel.readInt() != 0, parcel.readInt() == 0 ? null : AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult.CREATOR.createFromParcel(parcel) : null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult[i16];
    }
}
