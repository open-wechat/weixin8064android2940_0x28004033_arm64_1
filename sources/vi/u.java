package vi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.util.NativeMemInfo;

/* loaded from: classes10.dex */
public final class u implements Parcelable.Creator {
    public u(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new NativeMemInfo(parcel.readLong(), parcel.readLong(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NativeMemInfo[i16];
    }
}
