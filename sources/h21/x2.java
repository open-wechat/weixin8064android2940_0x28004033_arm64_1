package h21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;

/* loaded from: classes8.dex */
public final class x2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new WeAppHalfScreenStatusChangeListener(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WeAppHalfScreenStatusChangeListener[i16];
    }
}
