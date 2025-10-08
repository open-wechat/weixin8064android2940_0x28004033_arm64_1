package com.tencent.mm.plugin.webview.modeltools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WebViewClipBoardHelper$ClipBoardDataWrapper(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewClipBoardHelper$ClipBoardDataWrapper[i16];
    }
}
