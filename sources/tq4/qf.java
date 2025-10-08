package tq4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.protocal.GeneralControlWrapper;

/* loaded from: classes6.dex */
public class qf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GeneralControlWrapper(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GeneralControlWrapper[i16];
    }
}
