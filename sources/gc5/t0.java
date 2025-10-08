package gc5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.qbar.WxQBarPoint;

/* loaded from: classes13.dex */
public final class t0 implements Parcelable.Creator {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new WxQBarPoint(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxQBarPoint[i16];
    }
}
