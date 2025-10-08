package fj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiPullData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MagicAdIPCCgiPullData(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicAdIPCCgiPullData[i16];
    }
}
