package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
public final class c implements Parcelable.Creator {
    public c(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandProxyUIProcessTask$ProcessResult() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayUtils$ProxyMMActivityResultResult
            public static final c CREATOR = new c(null);

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
            public void readParcel(Parcel parcel2) {
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                kotlin.jvm.internal.o.g(parcel2, "parcel");
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandJsApiPayUtils$ProxyMMActivityResultResult[i16];
    }
}
