package w6;

import android.os.Parcel;
import android.os.Parcelable;
import coil.size.PixelSize;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new PixelSize(parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PixelSize[i16];
    }
}
