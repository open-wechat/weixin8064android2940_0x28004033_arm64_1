package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class g5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiOpenBizPublishImage$IPCBizPublishImageRet(parcel.readInt() != 0, parcel.readString(), (IPCString) parcel.readParcelable(JsApiOpenBizPublishImage$IPCBizPublishImageRet.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenBizPublishImage$IPCBizPublishImageRet[i16];
    }
}
