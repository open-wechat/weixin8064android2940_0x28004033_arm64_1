package bv2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.luggage.api.GameInputConfig;

/* loaded from: classes.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameInputConfig(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameInputConfig[i16];
    }
}
