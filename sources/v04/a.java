package v04;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(parcel.readParcelable(SnsDraftMultiPicItems.class.getClassLoader()));
        }
        SnsDraftMultiPicItems snsDraftMultiPicItems = new SnsDraftMultiPicItems(arrayList);
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        return snsDraftMultiPicItems;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        SnsDraftMultiPicItems[] snsDraftMultiPicItemsArr = new SnsDraftMultiPicItems[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsDraftMultiPicItems$Creator");
        return snsDraftMultiPicItemsArr;
    }
}
