package lw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        o.g(source, "source");
        return new SubscribeMsgTmpItem(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeMsgTmpItem[i16];
    }
}
