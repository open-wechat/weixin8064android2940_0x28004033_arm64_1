package lp3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.setting.model.ShowMuteModeToastEvent;

/* loaded from: classes8.dex */
public final class m0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new ShowMuteModeToastEvent(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ShowMuteModeToastEvent[i16];
    }
}
