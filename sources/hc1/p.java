package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRegisterTask;

/* loaded from: classes8.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandRegisterTask((RuntimeInfo) parcel.readParcelable(AppBrandRegisterTask.class.getClassLoader()), (ICommLibReader) parcel.readParcelable(AppBrandRegisterTask.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandRegisterTask[i16];
    }
}
