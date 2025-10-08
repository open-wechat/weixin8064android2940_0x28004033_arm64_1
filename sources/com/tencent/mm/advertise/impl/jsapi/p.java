package com.tencent.mm.advertise.impl.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(parcel.readParcelable(MBJsApiGetAdPushMsg$AdPushMsgListWrapper.class.getClassLoader()));
        }
        return new MBJsApiGetAdPushMsg$AdPushMsgListWrapper(arrayList, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MBJsApiGetAdPushMsg$AdPushMsgListWrapper[i16];
    }
}
