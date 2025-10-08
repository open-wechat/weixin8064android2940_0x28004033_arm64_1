package pw3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.data.SnsCmdList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
        SnsCmdList snsCmdList = new SnsCmdList();
        int i16 = parcel.readInt();
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        snsCmdList.f154207d = i16;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        List list = snsCmdList.f154209f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        ((LinkedList) list).clear();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            int i19 = snsCmdList.f154207d;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            if (i18 >= i19) {
                break;
            }
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            ((LinkedList) list).add(Integer.valueOf(parcel.readInt()));
            i18++;
        }
        int i26 = parcel.readInt();
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        snsCmdList.f154208e = i26;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        List list2 = snsCmdList.f154210g;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.data.SnsCmdList");
        ((LinkedList) list2).clear();
        while (true) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            int i27 = snsCmdList.f154208e;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            if (i17 >= i27) {
                SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
                SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
                return snsCmdList;
            }
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            ((LinkedList) list2).add(Integer.valueOf(parcel.readInt()));
            i17++;
        }
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
        SnsCmdList[] snsCmdListArr = new SnsCmdList[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.data.SnsCmdList$1");
        return snsCmdListArr;
    }
}
