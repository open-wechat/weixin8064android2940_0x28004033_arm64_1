package wk3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.remittance.bankcard.model.EnterTimeParcel;

/* loaded from: classes4.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new EnterTimeParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new EnterTimeParcel[i16];
    }
}
