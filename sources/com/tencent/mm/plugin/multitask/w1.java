package com.tencent.mm.plugin.multitask;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public final class w1 implements Parcelable.Creator {
    public w1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new PluginMultiTaskUIServiceProxy$IPCAnimationConfig(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PluginMultiTaskUIServiceProxy$IPCAnimationConfig[i16];
    }
}
