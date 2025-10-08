package com.tencent.mm.ui.widget.cedit.util;

import android.os.Parcel;
import android.os.Parcelable;
import h55.a;

/* loaded from: classes11.dex */
public class ParcelableParcel implements Parcelable {
    public static final Parcelable.ClassLoaderCreator<ParcelableParcel> CREATOR = new a();

    /* renamed from: d */
    public final Parcel f198238d;

    public ParcelableParcel(Parcel parcel, ClassLoader classLoader) {
        int i16;
        Parcel parcelObtain = Parcel.obtain();
        this.f198238d = parcelObtain;
        int i17 = parcel.readInt();
        if (i17 < 0) {
            throw new IllegalArgumentException("Negative size read from parcel");
        }
        int iDataPosition = parcel.dataPosition();
        if (i17 == 0) {
            i16 = iDataPosition;
        } else {
            if ((i17 <= 0 || iDataPosition > Integer.MAX_VALUE - i17) && (i17 >= 0 || iDataPosition < Integer.MIN_VALUE - i17)) {
                throw new IllegalArgumentException("Addition overflow: " + iDataPosition + " + " + i17);
            }
            i16 = iDataPosition + i17;
        }
        parcel.setDataPosition(i16);
        parcelObtain.appendFrom(parcel, iDataPosition, i17);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        Parcel parcel2 = this.f198238d;
        parcel.writeInt(parcel2.dataSize());
        parcel.appendFrom(parcel2, 0, parcel2.dataSize());
    }
}
