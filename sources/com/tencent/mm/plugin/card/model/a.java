package com.tencent.mm.plugin.card.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.card.model.CardGiftInfo;

/* loaded from: classes10.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CardGiftInfo.AcceptedCardItem(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CardGiftInfo.AcceptedCardItem[i16];
    }
}
