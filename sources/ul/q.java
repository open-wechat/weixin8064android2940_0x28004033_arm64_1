package ul;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.cache.MCacheItem;

/* loaded from: classes9.dex */
public class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MCacheItem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MCacheItem[i16];
    }
}
