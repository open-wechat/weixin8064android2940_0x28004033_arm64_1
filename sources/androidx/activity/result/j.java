package androidx.activity.result;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new IntentSenderRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IntentSenderRequest[i16];
    }
}
