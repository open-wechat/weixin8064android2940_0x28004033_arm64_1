package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserAvatarInfo;

/* loaded from: classes8.dex */
public final class u implements Parcelable.Creator {
    public u(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new MMUserAvatarInfo.MMUserAvatarItem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMUserAvatarInfo.MMUserAvatarItem[i16];
    }
}
