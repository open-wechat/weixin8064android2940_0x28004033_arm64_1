package wk3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;

/* loaded from: classes4.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BankcardElemParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BankcardElemParcel[i16];
    }
}
