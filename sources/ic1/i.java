package ic1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsIPCData;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;

/* loaded from: classes8.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new TipsIPCData((TipsMsgInfo) parcel.readParcelable(TipsIPCData.class.getClassLoader()), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TipsIPCData[i16];
    }
}
