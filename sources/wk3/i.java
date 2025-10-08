package wk3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;

/* loaded from: classes8.dex */
public class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new TransferRecordParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TransferRecordParcel[i16];
    }
}
