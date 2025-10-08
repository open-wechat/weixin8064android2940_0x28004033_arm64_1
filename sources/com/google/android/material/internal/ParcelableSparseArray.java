package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import v9.w;

/* loaded from: classes10.dex */
public class ParcelableSparseArray extends SparseArray<Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ParcelableSparseArray> CREATOR = new w();

    public ParcelableSparseArray(Parcel parcel, ClassLoader classLoader) {
        int i16 = parcel.readInt();
        int[] iArr = new int[i16];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        for (int i17 = 0; i17 < i16; i17++) {
            put(iArr[i17], parcelableArray[i17]);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int size = size();
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i17 = 0; i17 < size; i17++) {
            iArr[i17] = keyAt(i17);
            parcelableArr[i17] = valueAt(i17);
        }
        parcel.writeInt(size);
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i16);
    }
}
