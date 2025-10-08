package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class u1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        ICommLibReader iCommLibReader = (ICommLibReader) parcel.readParcelable(WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams.class.getClassLoader());
        String string = parcel.readString();
        return new WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams(iCommLibReader, string != null ? l3.f85522f.a(string) : null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams[i16];
    }
}
