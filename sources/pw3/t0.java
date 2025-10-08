package pw3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.data.SnsTagList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
        SnsTagList snsTagList = new SnsTagList();
        int i16 = parcel.readInt();
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.data.SnsTagList");
        snsTagList.f154211d = i16;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.data.SnsTagList");
        int i17 = 0;
        while (true) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsTagList");
            int i18 = snsTagList.f154211d;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsTagList");
            if (i17 >= i18) {
                SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
                SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
                return snsTagList;
            }
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsTagList");
            List list = snsTagList.f154212e;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsTagList");
            ((LinkedList) list).add(Long.valueOf(parcel.readLong()));
            i17++;
        }
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
        SnsTagList[] snsTagListArr = new SnsTagList[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsTagList$1");
        return snsTagListArr;
    }
}
