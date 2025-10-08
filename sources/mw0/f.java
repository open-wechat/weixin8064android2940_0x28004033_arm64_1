package mw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.api.ISubscribeMsgService$Companion$SubscribeMsgListWrapper;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f implements Parcelable.Creator {
    public f(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new ISubscribeMsgService$Companion$SubscribeMsgListWrapper(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ISubscribeMsgService$Companion$SubscribeMsgListWrapper[i16];
    }
}
