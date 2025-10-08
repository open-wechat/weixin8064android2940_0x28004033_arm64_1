package ib1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;

/* loaded from: classes8.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppRuntimeApiPermissionBundle(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppRuntimeApiPermissionBundle[i16];
    }
}
