package mx3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        AdLandingPageChattingTask adLandingPageChattingTask = new AdLandingPageChattingTask(parcel);
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        return adLandingPageChattingTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        AdLandingPageChattingTask[] adLandingPageChattingTaskArr = new AdLandingPageChattingTask[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$2");
        return adLandingPageChattingTaskArr;
    }
}
