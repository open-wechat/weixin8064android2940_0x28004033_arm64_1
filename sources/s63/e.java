package s63;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;

/* loaded from: classes4.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SightCaptureResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SightCaptureResult[i16];
    }
}
