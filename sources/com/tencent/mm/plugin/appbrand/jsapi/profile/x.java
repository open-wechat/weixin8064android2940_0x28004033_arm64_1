package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        z zVar;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        y yVar = z.f77944e;
        int i16 = parcel.readInt();
        yVar.getClass();
        z[] zVarArrValues = z.values();
        int length = zVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                zVar = null;
                break;
            }
            zVar = zVarArrValues[i17];
            if (i16 == zVar.f77950d) {
                break;
            }
            i17++;
        }
        if (zVar == null) {
            zVar = z.f77947h;
        }
        return new JumpToProfileResult(zVar, parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JumpToProfileResult[i16];
    }
}
