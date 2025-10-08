package cb;

import android.os.Parcel;
import android.os.Parcelable;
import com.iqoo.secure.antifraud.thirdpart.CheckRiskResult;

/* loaded from: classes11.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CheckRiskResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CheckRiskResult[i16];
    }
}
