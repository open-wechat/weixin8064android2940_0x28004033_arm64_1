package ud3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.order.model.ProductSectionItem;

/* loaded from: classes10.dex */
public class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ProductSectionItem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ProductSectionItem[i16];
    }
}
