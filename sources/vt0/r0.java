package vt0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;

/* loaded from: classes8.dex */
public class r0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new LaunchParamsOptional(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LaunchParamsOptional[i16];
    }
}
