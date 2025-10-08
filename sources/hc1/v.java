package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandStashRuntimeTask;

/* loaded from: classes8.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandStashRuntimeTask((RuntimeInfo) parcel.readParcelable(AppBrandStashRuntimeTask.class.getClassLoader()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandStashRuntimeTask[i16];
    }
}
