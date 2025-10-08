package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class l implements Parcelable.Creator {
    public l(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new EnterWCCoinHomePageResult(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new EnterWCCoinHomePageResult[i16];
    }
}
