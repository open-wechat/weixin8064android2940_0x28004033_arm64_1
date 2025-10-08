package com.tencent.mm.plugin.magicbrush;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class m4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        HashSet hashSet = new HashSet(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            hashSet.add(parcel.readSerializable());
        }
        int i18 = parcel.readInt();
        HashSet hashSet2 = new HashSet(i18);
        for (int i19 = 0; i19 != i18; i19++) {
            hashSet2.add(parcel.readString());
        }
        return new MBBuildConfig(hashSet, hashSet2, parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readParcelable(MBBuildConfig.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MBBuildConfig[i16];
    }
}
