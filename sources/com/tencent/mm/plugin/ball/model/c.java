package com.tencent.mm.plugin.ball.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes9.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BallInfo.BallCollapseInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BallInfo.BallCollapseInfo[i16];
    }
}
