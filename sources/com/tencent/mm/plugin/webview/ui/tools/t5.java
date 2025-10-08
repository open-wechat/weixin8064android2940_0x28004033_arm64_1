package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class t5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WebViewLongClickHelper$CancelRecogQBarData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewLongClickHelper$CancelRecogQBarData[i16];
    }
}
