package com.tencent.mm.modelsimple;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BindWordingContent(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BindWordingContent[i16];
    }
}
