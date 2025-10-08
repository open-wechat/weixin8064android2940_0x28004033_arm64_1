package td0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;

/* loaded from: classes6.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameWebPerformanceInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameWebPerformanceInfo[i16];
    }
}
