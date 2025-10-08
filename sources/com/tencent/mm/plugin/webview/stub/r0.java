package com.tencent.mm.plugin.webview.stub;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.webview.stub.WebViewStubTempUI;

/* loaded from: classes.dex */
public class r0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WebViewStubTempUI.StartActivityForResultTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewStubTempUI.StartActivityForResultTask[i16];
    }
}
