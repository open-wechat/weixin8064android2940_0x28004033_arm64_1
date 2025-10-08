package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class u5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WebViewLongClickHelper$ImageQBarData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewLongClickHelper$ImageQBarData[i16];
    }
}
