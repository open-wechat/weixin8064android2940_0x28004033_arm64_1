package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u7 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        long j16 = parcel.readLong();
        long j17 = parcel.readLong();
        long j18 = parcel.readLong();
        long j19 = parcel.readLong();
        if (parcel.readInt() == 0) {
            arrayList = null;
        } else {
            int i18 = parcel.readInt();
            arrayList = new ArrayList(i18);
            int i19 = 0;
            while (i19 != i18) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
                i19++;
                i18 = i18;
            }
        }
        return new WxaCommonLibRecord(i16, i17, string, string2, string3, j16, j17, j18, j19, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaCommonLibRecord[i16];
    }
}
