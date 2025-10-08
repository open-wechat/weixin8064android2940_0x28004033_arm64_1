package qv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelscan.ScanCodeInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new ScanCodeInfo(parcel.readString(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ScanCodeInfo[i16];
    }
}
