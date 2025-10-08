package com.tencent.mm.plugin.magicbrush.jsapi.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import com.tencent.mm.plugin.magicbrush.jsapi.base.CallbackType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new CallbackType.Event((MBJsEventBase) parcel.readParcelable(CallbackType.Event.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CallbackType.Event[i16];
    }
}
