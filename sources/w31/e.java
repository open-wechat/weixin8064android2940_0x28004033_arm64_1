package w31;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$AddressNode;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectResponse;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(AddressSelectorContract$AddressNode.CREATOR.createFromParcel(parcel));
        }
        return new AddressSelectorContract$SelectResponse(arrayList, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AddressSelectorContract$SelectResponse[i16];
    }
}
