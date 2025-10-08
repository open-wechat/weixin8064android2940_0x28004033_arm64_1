package w6;

import android.os.Parcel;
import android.os.Parcelable;
import coil.size.OriginalSize;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        parcel.readInt();
        return OriginalSize.f25613d;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OriginalSize[i16];
    }
}
