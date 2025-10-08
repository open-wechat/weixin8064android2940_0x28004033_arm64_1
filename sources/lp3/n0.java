package lp3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.setting.model.SwitchAccountModel;

/* loaded from: classes9.dex */
public class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SwitchAccountModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SwitchAccountModel[i16];
    }
}
