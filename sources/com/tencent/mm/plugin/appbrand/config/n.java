package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;

/* loaded from: classes14.dex */
public final class n implements Parcelable.Creator {
    public n(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.readStrongBinder();
        return new HalfScreenConfig.HalfScreenHeaderTipsListenerProxy(null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HalfScreenConfig.HalfScreenHeaderTipsListenerProxy[i16];
    }
}
