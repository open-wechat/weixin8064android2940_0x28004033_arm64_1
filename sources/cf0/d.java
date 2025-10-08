package cf0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCFloat;

/* loaded from: classes9.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        IPCFloat iPCFloat = new IPCFloat();
        iPCFloat.f64403d = parcel.readFloat();
        return iPCFloat;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCFloat[i16];
    }
}
