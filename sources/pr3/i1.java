package pr3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        kotlin.jvm.internal.o.g(parcel, "parcel");
        ViewPositionAndSize viewPositionAndSize = new ViewPositionAndSize(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        return viewPositionAndSize;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        ViewPositionAndSize[] viewPositionAndSizeArr = new ViewPositionAndSize[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize$Creator");
        return viewPositionAndSizeArr;
    }
}
