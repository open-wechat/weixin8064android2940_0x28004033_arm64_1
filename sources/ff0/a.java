package ff0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.wx_extension.service.IPCRunCgiRespWrapper;

/* loaded from: classes8.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new IPCRunCgiRespWrapper(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCRunCgiRespWrapper[i16];
    }
}
