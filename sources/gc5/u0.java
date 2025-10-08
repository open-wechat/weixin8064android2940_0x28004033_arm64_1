package gc5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.qbar.WxQBarResult;

/* loaded from: classes13.dex */
public class u0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WxQBarResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxQBarResult[i16];
    }
}
