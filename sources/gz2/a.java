package gz2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.kidswatch.model.KidsWatchAcctInfo;

/* loaded from: classes12.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new KidsWatchAcctInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new KidsWatchAcctInfo[i16];
    }
}
