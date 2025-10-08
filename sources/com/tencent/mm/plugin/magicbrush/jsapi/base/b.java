package com.tencent.mm.plugin.magicbrush.jsapi.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.jsapi.base.CallbackType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new CallbackType.FinalCallback((IPCString) parcel.readParcelable(CallbackType.FinalCallback.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CallbackType.FinalCallback[i16];
    }
}
