package fj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiPullData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MagicAdIPCCgiData(f.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : MagicAdIPCCgiPullData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? MagicAdIPCCgiReportData.CREATOR.createFromParcel(parcel) : null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicAdIPCCgiData[i16];
    }
}
