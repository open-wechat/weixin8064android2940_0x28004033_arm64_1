package vt2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.api.GameShareOption;

/* loaded from: classes6.dex */
public class z0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameShareOption(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameShareOption[i16];
    }
}
