package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        long j16 = parcel.readLong();
        int i18 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i18);
        for (int i19 = 0; i19 != i18; i19++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        int i26 = parcel.readInt();
        ArrayList arrayList2 = new ArrayList(i26);
        for (int i27 = 0; i27 != i26; i27++) {
            arrayList2.add(Float.valueOf(parcel.readFloat()));
        }
        int i28 = parcel.readInt();
        ArrayList arrayList3 = new ArrayList(i28);
        for (int i29 = 0; i29 != i28; i29++) {
            arrayList3.add(Float.valueOf(parcel.readFloat()));
        }
        return new SkylineNativeViewManager$InnerMotionEvent(i16, i17, j16, arrayList, arrayList2, arrayList3);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SkylineNativeViewManager$InnerMotionEvent[i16];
    }
}
