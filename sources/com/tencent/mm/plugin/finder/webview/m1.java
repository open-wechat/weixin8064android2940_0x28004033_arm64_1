package com.tencent.mm.plugin.finder.webview;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class m1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WebViewLongClickHelper$ScanImageData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewLongClickHelper$ScanImageData[i16];
    }
}
