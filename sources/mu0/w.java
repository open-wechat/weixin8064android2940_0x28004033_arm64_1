package mu0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelcontrol.VideoTransPara;

/* loaded from: classes10.dex */
public class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new VideoTransPara(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VideoTransPara[i16];
    }
}
