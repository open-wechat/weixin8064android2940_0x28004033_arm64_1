package sg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.battery.accumulate.AccProcessStats;

/* loaded from: classes8.dex */
public final class h implements Parcelable.Creator {
    public h(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        AccProcessStats accProcessStats = new AccProcessStats();
        accProcessStats.f33963d = parcel.readLong();
        accProcessStats.f33964e = parcel.readLong();
        accProcessStats.f33965f = parcel.readLong();
        return accProcessStats;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AccProcessStats[i16];
    }
}
