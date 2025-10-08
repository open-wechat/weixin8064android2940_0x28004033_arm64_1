package sg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.battery.accumulate.AccPowerStats;

/* loaded from: classes11.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        AccPowerStats accPowerStats = new AccPowerStats(null);
        accPowerStats.readFromParcel(parcel);
        return accPowerStats;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AccPowerStats[i16];
    }
}
