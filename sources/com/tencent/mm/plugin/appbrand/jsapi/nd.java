package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class nd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest[i16];
    }
}
