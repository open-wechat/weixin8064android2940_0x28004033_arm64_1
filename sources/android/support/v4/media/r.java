package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RatingCompat(parcel.readInt(), parcel.readFloat());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RatingCompat[i16];
    }
}
