package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        JsApiScanCode$GetA8KeyTask jsApiScanCode$GetA8KeyTask = new JsApiScanCode$GetA8KeyTask();
        jsApiScanCode$GetA8KeyTask.q(parcel);
        return jsApiScanCode$GetA8KeyTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiScanCode$GetA8KeyTask[i16];
    }
}
