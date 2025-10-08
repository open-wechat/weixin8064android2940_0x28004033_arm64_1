package vi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.util.JavaMemInfo;

/* loaded from: classes10.dex */
public final class f implements Parcelable.Creator {
    public f(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JavaMemInfo(parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JavaMemInfo[i16];
    }
}
