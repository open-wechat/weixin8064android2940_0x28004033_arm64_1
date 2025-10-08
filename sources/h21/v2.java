package h21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;

/* loaded from: classes3.dex */
public final class v2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new WeAppHalfScreenHeaderTipsListener(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WeAppHalfScreenHeaderTipsListener[i16];
    }
}
