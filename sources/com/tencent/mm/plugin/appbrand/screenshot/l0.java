package com.tencent.mm.plugin.appbrand.screenshot;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public final class l0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new RecordScreenshotTakeReactor$ScreenshotMoveInfo(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RecordScreenshotTakeReactor$ScreenshotMoveInfo[i16];
    }
}
