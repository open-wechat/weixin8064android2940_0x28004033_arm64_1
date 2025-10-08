package cf0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        IPCBoolean iPCBoolean = new IPCBoolean();
        iPCBoolean.f64400d = parcel.readInt() == 1;
        return iPCBoolean;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCBoolean[i16];
    }
}
