package ic1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.tipsmsg.AppBrandOnGetTipsMsg;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(parcel.readParcelable(AppBrandOnGetTipsMsg.class.getClassLoader()));
        }
        return new AppBrandOnGetTipsMsg(string, arrayList, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandOnGetTipsMsg[i16];
    }
}
