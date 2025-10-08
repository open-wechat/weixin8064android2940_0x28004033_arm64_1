package l53;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mediabasic.data.MediaDurationInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MediaDurationInfo(parcel.readLong(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MediaDurationInfo[i16];
    }
}
