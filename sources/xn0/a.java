package xn0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.miniutil.MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent;

/* loaded from: classes6.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent[i16];
    }
}
