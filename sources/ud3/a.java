package ud3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.order.model.MallOrderDetailObject$HelpCenter;

/* loaded from: classes9.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MallOrderDetailObject$HelpCenter(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MallOrderDetailObject$HelpCenter[i16];
    }
}
