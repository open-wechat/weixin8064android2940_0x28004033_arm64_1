package xs3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        o.g(parcel, "parcel");
        PreloadInfo preloadInfo = new PreloadInfo(parcel.readString());
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        return preloadInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        PreloadInfo[] preloadInfoArr = new PreloadInfo[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo$Creator");
        return preloadInfoArr;
    }
}
