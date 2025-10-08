package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimeCheckResetToTopOfStackMessage;

/* loaded from: classes8.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandRuntimeCheckResetToTopOfStackMessage(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandRuntimeCheckResetToTopOfStackMessage[i16];
    }
}
