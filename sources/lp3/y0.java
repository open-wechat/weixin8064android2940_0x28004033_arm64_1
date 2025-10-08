package lp3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.setting.model.UserAuthItemParcelable;

/* loaded from: classes4.dex */
public class y0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        UserAuthItemParcelable userAuthItemParcelable = new UserAuthItemParcelable();
        userAuthItemParcelable.f150686d = parcel.readString();
        userAuthItemParcelable.f150687e = parcel.readString();
        userAuthItemParcelable.f150688f = parcel.readInt();
        userAuthItemParcelable.f150689g = parcel.readInt();
        return userAuthItemParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new UserAuthItemParcelable[i16];
    }
}
