package o01;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.address.model.RcptItem;

/* loaded from: classes.dex */
public class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RcptItem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RcptItem[i16];
    }
}
