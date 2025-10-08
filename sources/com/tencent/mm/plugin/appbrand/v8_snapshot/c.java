package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        int i16 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            linkedHashMap.put(parcel.readString(), Integer.valueOf(parcel.readInt()));
        }
        return new AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult(string, linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult[i16];
    }
}
