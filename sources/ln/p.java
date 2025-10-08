package ln;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.choosemsgfile.compat.MsgFile;

/* loaded from: classes3.dex */
public class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MsgFile(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MsgFile[i16];
    }
}
