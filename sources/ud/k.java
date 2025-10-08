package ud;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.config.LaunchWxaAppInfoParcelized;
import com.tencent.luggage.sdk.config.LaunchWxaAppMigrateInfoParcelized;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;

/* loaded from: classes8.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new LaunchWxaAppInfoParcelized((AppRuntimeApiPermissionBundle) parcel.readParcelable(LaunchWxaAppInfoParcelized.class.getClassLoader()), parcel.readParcelable(LaunchWxaAppInfoParcelized.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : LaunchWxaAppMigrateInfoParcelized.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LaunchWxaAppInfoParcelized[i16];
    }
}
