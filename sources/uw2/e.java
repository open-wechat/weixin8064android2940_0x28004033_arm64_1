package uw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamesharecard.GameShareCardInfo;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new GameShareCardInfo(LiteAppBizDataInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameShareCardInfo[i16];
    }
}
