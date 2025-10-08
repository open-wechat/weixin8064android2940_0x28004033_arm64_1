package sj1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;

/* loaded from: classes6.dex */
public class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new TransferResultInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TransferResultInfo[i16];
    }
}
