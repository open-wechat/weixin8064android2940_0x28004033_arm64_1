package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/NewSDKInvokeProcess$NewSdkInvokeBackData", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class NewSDKInvokeProcess$NewSdkInvokeBackData implements Parcelable {
    public static final Parcelable.Creator<NewSDKInvokeProcess$NewSdkInvokeBackData> CREATOR = new c0();

    /* renamed from: d */
    public final WechatNativeExtraDataInvokeFunctionalPage f80657d;

    /* renamed from: e */
    public final String f80658e;

    public NewSDKInvokeProcess$NewSdkInvokeBackData(WechatNativeExtraDataInvokeFunctionalPage invokeReq, String str) {
        kotlin.jvm.internal.o.g(invokeReq, "invokeReq");
        this.f80657d = invokeReq;
        this.f80658e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewSDKInvokeProcess$NewSdkInvokeBackData)) {
            return false;
        }
        NewSDKInvokeProcess$NewSdkInvokeBackData newSDKInvokeProcess$NewSdkInvokeBackData = (NewSDKInvokeProcess$NewSdkInvokeBackData) obj;
        return kotlin.jvm.internal.o.b(this.f80657d, newSDKInvokeProcess$NewSdkInvokeBackData.f80657d) && kotlin.jvm.internal.o.b(this.f80658e, newSDKInvokeProcess$NewSdkInvokeBackData.f80658e);
    }

    public int hashCode() {
        int iHashCode = this.f80657d.hashCode() * 31;
        String str = this.f80658e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NewSdkInvokeBackData(invokeReq=" + this.f80657d + ", backData=" + this.f80658e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        this.f80657d.writeToParcel(out, i16);
        out.writeString(this.f80658e);
    }
}
