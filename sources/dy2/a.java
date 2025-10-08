package dy2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.honey_pay.model.HoneyPayCardType;

/* loaded from: classes4.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new HoneyPayCardType(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HoneyPayCardType[i16];
    }
}
