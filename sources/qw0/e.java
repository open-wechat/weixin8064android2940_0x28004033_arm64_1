package qw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements Parcelable.Creator {
    public e(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new SubscribeMsgSettingData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeMsgSettingData[i16];
    }
}
