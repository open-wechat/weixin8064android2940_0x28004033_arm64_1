package fl0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;

/* loaded from: classes10.dex */
public final class x3 implements Parcelable.Creator {
    public x3(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        String string = parcel.readString();
        kotlin.jvm.internal.o.d(string);
        String string2 = parcel.readString();
        kotlin.jvm.internal.o.d(string2);
        String string3 = parcel.readString();
        kotlin.jvm.internal.o.d(string3);
        String string4 = parcel.readString();
        kotlin.jvm.internal.o.d(string4);
        return new ProcessTracker$ProcessCallStats(i16, string, string2, string3, string4, parcel.readLong(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ProcessTracker$ProcessCallStats[i16];
    }
}
