package fl0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.matrix.battery.NetSceneProfiler$AccCgiStats;

/* loaded from: classes11.dex */
public final class t2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        NetSceneProfiler$AccCgiStats netSceneProfiler$AccCgiStats = new NetSceneProfiler$AccCgiStats();
        netSceneProfiler$AccCgiStats.readFromParcel(parcel);
        return netSceneProfiler$AccCgiStats;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NetSceneProfiler$AccCgiStats[i16];
    }
}
