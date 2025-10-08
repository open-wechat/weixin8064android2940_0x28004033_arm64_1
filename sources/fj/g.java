package fj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiCallbackData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MagicAdIPCCgiCallbackData(parcel.readInt() != 0, parcel.createByteArray(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicAdIPCCgiCallbackData[i16];
    }
}
