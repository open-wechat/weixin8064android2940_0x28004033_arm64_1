package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandUpdateTask;

/* loaded from: classes8.dex */
public final class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandUpdateTask((RuntimeInfo) parcel.readParcelable(AppBrandUpdateTask.class.getClassLoader()), (ICommLibReader) parcel.readParcelable(AppBrandUpdateTask.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandUpdateTask[i16];
    }
}
