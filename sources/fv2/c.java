package fv2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.luggage.ipc.CommonLogicTask;

/* loaded from: classes6.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CommonLogicTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CommonLogicTask[i16];
    }
}
