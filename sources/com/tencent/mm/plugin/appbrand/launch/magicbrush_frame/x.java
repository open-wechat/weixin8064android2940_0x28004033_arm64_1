package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class x implements Parcelable.Creator {
    public x(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new WAMagicBrushFrameLaunchParams(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WAMagicBrushFrameLaunchParams[i16];
    }
}
