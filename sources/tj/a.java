package tj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.analyse.DownloadAnalyse$AnalyseData;
import com.tencent.mm.analyse.DownloadAnalyse$DownloadIndicator;
import java.util.HashSet;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        HashSet hashSet = new HashSet(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            hashSet.add(DownloadAnalyse$DownloadIndicator.CREATOR.createFromParcel(parcel));
        }
        return new DownloadAnalyse$AnalyseData(hashSet);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DownloadAnalyse$AnalyseData[i16];
    }
}
