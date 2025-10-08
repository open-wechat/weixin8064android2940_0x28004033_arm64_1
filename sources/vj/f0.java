package vj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.api.EmotionStrategyInfo;

/* loaded from: classes3.dex */
public final class f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new EmotionStrategyInfo(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new EmotionStrategyInfo[i16];
    }
}
