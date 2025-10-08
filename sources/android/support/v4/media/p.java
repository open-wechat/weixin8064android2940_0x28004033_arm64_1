package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MediaMetadataCompat(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MediaMetadataCompat[i16];
    }
}
