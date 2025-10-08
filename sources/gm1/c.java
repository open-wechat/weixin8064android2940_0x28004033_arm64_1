package gm1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.card.model.CardGiftInfo;

/* loaded from: classes10.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CardGiftInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CardGiftInfo[i16];
    }
}
