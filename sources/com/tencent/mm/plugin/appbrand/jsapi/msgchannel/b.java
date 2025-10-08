package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(parcel.readParcelable(AppBrandOnReceiveCacheMsgChannelBatchIPCMessage.class.getClassLoader()));
        }
        return new AppBrandOnReceiveCacheMsgChannelBatchIPCMessage(string, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandOnReceiveCacheMsgChannelBatchIPCMessage[i16];
    }
}
