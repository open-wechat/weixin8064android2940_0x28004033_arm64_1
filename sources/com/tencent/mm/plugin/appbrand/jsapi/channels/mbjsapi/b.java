package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    public b(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new JsApiOpenChannelsActivityMB$EnterChannelActivityResult(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenChannelsActivityMB$EnterChannelActivityResult[i16];
    }
}
