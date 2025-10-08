package s63;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.SightParams;

/* loaded from: classes10.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SightParams(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SightParams[i16];
    }
}
