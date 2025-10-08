package pr3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(parcel.createByteArray());
        }
        MediaObjectList mediaObjectList = new MediaObjectList(arrayList);
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        return mediaObjectList;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        MediaObjectList[] mediaObjectListArr = new MediaObjectList[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList$Creator");
        return mediaObjectListArr;
    }
}
