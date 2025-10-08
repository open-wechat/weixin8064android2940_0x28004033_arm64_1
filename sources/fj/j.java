package fj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData;
import dj.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MagicAdIPCCgiReportData(e0.valueOf(parcel.readString()), parcel.readString(), parcel.createByteArray(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicAdIPCCgiReportData[i16];
    }
}
