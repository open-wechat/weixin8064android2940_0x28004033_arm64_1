package rg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.battery.TaskProfiler$AccTaskJiffyStats;

/* loaded from: classes11.dex */
public final class l1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        TaskProfiler$AccTaskJiffyStats taskProfiler$AccTaskJiffyStats = new TaskProfiler$AccTaskJiffyStats();
        taskProfiler$AccTaskJiffyStats.readFromParcel(parcel);
        return taskProfiler$AccTaskJiffyStats;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TaskProfiler$AccTaskJiffyStats[i16];
    }
}
