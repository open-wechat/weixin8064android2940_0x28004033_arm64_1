package cf0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCByte;

/* loaded from: classes6.dex */
public class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        IPCByte iPCByte = new IPCByte();
        iPCByte.f64401d = parcel.readByte();
        return iPCByte;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCByte[i16];
    }
}
