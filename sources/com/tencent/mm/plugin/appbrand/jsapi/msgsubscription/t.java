package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import ph5.p0;

/* loaded from: classes13.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        SubscribeMsgExecutor subscribeMsgExecutor = new SubscribeMsgExecutor(String.valueOf(parcel.readString()));
        List list = subscribeMsgExecutor.f77458h;
        RandomAccess randomAccessCreateTypedArrayList = parcel.createTypedArrayList(SubscribeMsgTmpItem.CREATOR);
        if (randomAccessCreateTypedArrayList == null) {
            randomAccessCreateTypedArrayList = p0.f327427d;
        }
        ((ArrayList) list).addAll(randomAccessCreateTypedArrayList);
        byte[] bArr = new byte[parcel.readInt()];
        subscribeMsgExecutor.f77457g = bArr;
        parcel.readByteArray(bArr);
        subscribeMsgExecutor.f77455e = (SubscribeMsgRequestDialogUiData) parcel.readParcelable(SubscribeMsgRequestDialogUiData.class.getClassLoader());
        return subscribeMsgExecutor;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeMsgExecutor[i16];
    }
}
