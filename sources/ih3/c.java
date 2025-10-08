package ih3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;

/* loaded from: classes13.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MallRechargeProduct(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MallRechargeProduct[i16];
    }
}
