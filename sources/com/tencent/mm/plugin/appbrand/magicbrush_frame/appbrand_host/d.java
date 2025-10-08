package com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage(parcel.readString(), parcel.readString(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage[i16];
    }
}
