package i7;

import android.os.Parcel;
import android.os.Parcelable;
import com.appaac.haptic.sync.VibrationPattern;

/* loaded from: classes12.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new VibrationPattern(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VibrationPattern[i16];
    }
}
