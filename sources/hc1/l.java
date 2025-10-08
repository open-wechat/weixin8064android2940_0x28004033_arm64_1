package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandNotifyPauseTask;

/* loaded from: classes8.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandNotifyPauseTask((RuntimeInfo) parcel.readParcelable(AppBrandNotifyPauseTask.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandNotifyPauseTask[i16];
    }
}
