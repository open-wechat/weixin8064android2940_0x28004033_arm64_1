package rl;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.brandService.GetBizResponse;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new GetBizResponse(parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GetBizResponse[i16];
    }
}
