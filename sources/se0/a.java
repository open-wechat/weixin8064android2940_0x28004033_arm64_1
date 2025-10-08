package se0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipc.GetSimpleDnsRequest;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new GetSimpleDnsRequest(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GetSimpleDnsRequest[i16];
    }
}
