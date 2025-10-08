package com.tencent.mm.plugin.scanner.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;

/* loaded from: classes7.dex */
public final class n0 implements Parcelable.Creator {
    public n0(kotlin.jvm.internal.i iVar) {
    }

    public final OfflineScanContext a(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        byte[] bArrDecode = Base64.decode(value, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
        return new OfflineScanContext(parcelObtain);
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new OfflineScanContext(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OfflineScanContext[i16];
    }
}
