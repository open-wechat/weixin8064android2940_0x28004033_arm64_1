package hc1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandClearCookiesMessage;

/* loaded from: classes6.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandClearCookiesMessage(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandClearCookiesMessage[i16];
    }
}
