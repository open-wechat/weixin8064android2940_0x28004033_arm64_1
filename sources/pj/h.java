package pj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.advertise.util.MagicAdPushMsg;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MagicAdPushMsg(parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicAdPushMsg[i16];
    }
}
