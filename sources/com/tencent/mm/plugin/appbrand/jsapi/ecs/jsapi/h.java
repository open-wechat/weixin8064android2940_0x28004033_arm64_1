package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new EcsActionHandlerDispatcher$IPCHandleEcsActionResult(parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new EcsActionHandlerDispatcher$IPCHandleEcsActionResult[i16];
    }
}
