package l53;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mediabasic.data.MediaDurationInfo;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MediaSingleInfo(a.valueOf(parcel.readString()), parcel.readString(), MediaDurationInfo.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MediaSingleInfo[i16];
    }
}
