package ud3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.order.model.MallTransactionObject;

/* loaded from: classes10.dex */
public class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MallTransactionObject(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MallTransactionObject[i16];
    }
}
