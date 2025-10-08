package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        b71.j jVar = (b71.j) ph5.z.Q(b71.j.values(), parcel.readInt());
        if (jVar == null) {
            jVar = b71.j.NO_UPDATE;
        }
        return new AppBrandPluginUpdateStatusChangeIPCMessage(string, string2, jVar, parcel.readString(), parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandPluginUpdateStatusChangeIPCMessage[i16];
    }
}
