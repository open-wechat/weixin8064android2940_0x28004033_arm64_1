package ez3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        kotlin.jvm.internal.o.g(parcel, "parcel");
        SnsUnreadSaveItem snsUnreadSaveItem = new SnsUnreadSaveItem(parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        return snsUnreadSaveItem;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        SnsUnreadSaveItem[] snsUnreadSaveItemArr = new SnsUnreadSaveItem[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem$Creator");
        return snsUnreadSaveItemArr;
    }
}
