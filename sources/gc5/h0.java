package gc5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.qbar.ScanDecodeFrameData;

/* loaded from: classes12.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new ScanDecodeFrameData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ScanDecodeFrameData[i16];
    }
}
