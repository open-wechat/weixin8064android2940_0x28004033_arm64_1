package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimePreloadNextInvoke;

/* loaded from: classes8.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandRuntimePreloadNextInvoke((LuggageServiceType) parcel.readParcelable(AppBrandRuntimePreloadNextInvoke.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandRuntimePreloadNextInvoke[i16];
    }
}
