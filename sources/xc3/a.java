package xc3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;

/* loaded from: classes11.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AudioModeStatus(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AudioModeStatus[i16];
    }
}
