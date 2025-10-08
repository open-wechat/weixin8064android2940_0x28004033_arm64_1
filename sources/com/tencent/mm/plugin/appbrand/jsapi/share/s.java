package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiShareAppMessageBase$ShareDialogTodoReportData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiShareAppMessageBase$ShareDialogTodoReportData[i16];
    }
}
