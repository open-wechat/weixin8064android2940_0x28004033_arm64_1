package com.tencent.mm.plugin.finder.webview;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class g1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WebViewLongClickHelper$CancelRecogQBarData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewLongClickHelper$CancelRecogQBarData[i16];
    }
}
