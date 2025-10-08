package com.tencent.mm.plugin.appbrand.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUIDeclarePromptIPC;

/* loaded from: classes3.dex */
public class w8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandUIDeclarePromptIPC.IPCDeclarePromptCallbackParam(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandUIDeclarePromptIPC.IPCDeclarePromptCallbackParam[i16];
    }
}
