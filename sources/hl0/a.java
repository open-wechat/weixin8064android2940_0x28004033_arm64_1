package hl0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        AccProcLifeStats accProcLifeStats = new AccProcLifeStats();
        accProcLifeStats.readFromParcel(parcel);
        return accProcLifeStats;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AccProcLifeStats[i16];
    }
}
