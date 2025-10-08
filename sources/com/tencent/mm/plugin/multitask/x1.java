package com.tencent.mm.plugin.multitask;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public final class x1 implements Parcelable.Creator {
    public x1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        PluginMultiTaskUIServiceProxy$IPCPoint pluginMultiTaskUIServiceProxy$IPCPoint = new PluginMultiTaskUIServiceProxy$IPCPoint();
        int i16 = parcel.readInt();
        Point point = pluginMultiTaskUIServiceProxy$IPCPoint.f141598d;
        point.x = i16;
        point.y = parcel.readInt();
        return pluginMultiTaskUIServiceProxy$IPCPoint;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PluginMultiTaskUIServiceProxy$IPCPoint[i16];
    }
}
