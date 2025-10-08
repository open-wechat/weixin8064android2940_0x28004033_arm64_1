package vi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.util.ProcessInfo;

/* loaded from: classes10.dex */
public final class v implements Parcelable.Creator {
    public v(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        String string = parcel.readString();
        String str = string != null ? string : "default";
        String string2 = parcel.readString();
        byte b16 = (byte) 0;
        return new ProcessInfo(i16, str, string2 != null ? string2 : "default", parcel.readByte() != b16, parcel.readByte() != b16);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ProcessInfo[i16];
    }
}
