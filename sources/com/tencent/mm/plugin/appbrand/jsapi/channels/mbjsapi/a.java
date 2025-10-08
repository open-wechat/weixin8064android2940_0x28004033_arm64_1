package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    public a(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new JsApiOpenChannelsActivityMB$EnterChannelActivityRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenChannelsActivityMB$EnterChannelActivityRequest[i16];
    }
}
