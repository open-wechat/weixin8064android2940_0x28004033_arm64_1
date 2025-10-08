package se0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipc.GetSimpleDnsResponse;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new GetSimpleDnsResponse(parcel.createStringArrayList());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GetSimpleDnsResponse[i16];
    }
}
