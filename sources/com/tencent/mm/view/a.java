package com.tencent.mm.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.view.PhotoView;

/* loaded from: classes12.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new PhotoView.Info(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PhotoView.Info[i16];
    }
}
