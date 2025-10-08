package vt2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.api.GameInputConfig;

/* loaded from: classes9.dex */
public class t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameInputConfig(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameInputConfig[i16];
    }
}
