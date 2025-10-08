package bv2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.luggage.api.GameAtSomeoneConfig;

/* loaded from: classes9.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameAtSomeoneConfig(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameAtSomeoneConfig[i16];
    }
}
