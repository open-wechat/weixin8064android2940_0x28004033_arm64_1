package vi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.util.SystemInfo;

/* loaded from: classes10.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new SystemInfo(parcel.readLong(), parcel.readLong(), parcel.readByte() != ((byte) 0), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SystemInfo[i16];
    }
}
