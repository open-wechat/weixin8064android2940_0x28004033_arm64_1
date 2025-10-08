package com.tencent.mm.plugin.magicbrush;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.magicbrush.IMBAppBrandExportFeature$ServerEvent;

/* loaded from: classes8.dex */
public final class q3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.readInt();
        return new IMBAppBrandExportFeature$ServerEvent.CleanUpPkgImplsEvent();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IMBAppBrandExportFeature$ServerEvent.CleanUpPkgImplsEvent[i16];
    }
}
