package com.tencent.mm.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        SubscribeMsgRequestDialogUiData.ItemUiData itemUiData = new SubscribeMsgRequestDialogUiData.ItemUiData();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        itemUiData.f67657d = string;
        itemUiData.f67658e = parcel.readInt();
        itemUiData.f67659f = parcel.readInt() == 1;
        itemUiData.f67660g = parcel.readInt() == 0;
        return itemUiData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeMsgRequestDialogUiData.ItemUiData[i16];
    }
}
