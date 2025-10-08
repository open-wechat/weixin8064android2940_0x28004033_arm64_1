package xc3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.normsg.api.CameraStatus;

/* loaded from: classes11.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CameraStatus(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CameraStatus[i16];
    }
}
