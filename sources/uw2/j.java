package uw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new LiteAppBizDataInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LiteAppBizDataInfo[i16];
    }
}
