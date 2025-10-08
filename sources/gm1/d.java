package gm1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.card.model.CardInfo;

/* loaded from: classes13.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CardInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CardInfo[i16];
    }
}
