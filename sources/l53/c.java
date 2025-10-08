package l53;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MediaErrorInfo(h.valueOf(parcel.readString()), parcel.readInt(), parcel.readString(), parcel.readBundle(MediaErrorInfo.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MediaErrorInfo[i16];
    }
}
