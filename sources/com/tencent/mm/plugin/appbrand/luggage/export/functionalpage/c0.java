package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new NewSDKInvokeProcess$NewSdkInvokeBackData(WechatNativeExtraDataInvokeFunctionalPage.CREATOR.createFromParcel(parcel), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NewSDKInvokeProcess$NewSdkInvokeBackData[i16];
    }
}
