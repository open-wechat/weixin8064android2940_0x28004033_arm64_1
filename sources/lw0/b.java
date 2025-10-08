package lw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new SubscribeMsgRequestDialogUiData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeMsgRequestDialogUiData[i16];
    }
}
