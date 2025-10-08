package lw0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.WordingInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new WordingInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WordingInfo[i16];
    }
}
