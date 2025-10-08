package androidx.activity.result;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ActivityResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ActivityResult[i16];
    }
}
