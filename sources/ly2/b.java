package ly2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;

/* loaded from: classes9.dex */
public class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new TinkerSyncResponse(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TinkerSyncResponse[i16];
    }
}
