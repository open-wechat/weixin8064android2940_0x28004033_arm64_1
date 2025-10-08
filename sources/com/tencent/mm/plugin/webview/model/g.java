package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            linkedHashMap.put(parcel.readString(), parcel.readString());
        }
        return new AISummarySearchLogic$ResponseWrapper(linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AISummarySearchLogic$ResponseWrapper[i16];
    }
}
