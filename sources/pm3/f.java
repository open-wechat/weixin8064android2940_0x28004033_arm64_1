package pm3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.rtos.model.RtosQuickReply;
import com.tencent.mm.plugin.rtos.model.RtosQuickReplyList;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(RtosQuickReply.CREATOR.createFromParcel(parcel));
        }
        return new RtosQuickReplyList(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RtosQuickReplyList[i16];
    }
}
