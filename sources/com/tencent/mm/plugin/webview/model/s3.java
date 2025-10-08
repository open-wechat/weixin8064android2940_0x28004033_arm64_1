package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class s3 implements Parcelable.Creator {
    public s3(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new WebViewEventReporter$Companion$IPCWebViewEventData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewEventReporter$Companion$IPCWebViewEventData[i16];
    }
}
