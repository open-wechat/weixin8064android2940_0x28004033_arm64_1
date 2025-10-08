package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;
import wq4.lu2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/OpenChannelsRewardedVideoAdResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/channels/t0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class OpenChannelsRewardedVideoAdResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final t0 CREATOR = new t0(null);

    /* renamed from: d */
    public final int f75686d;

    /* renamed from: e */
    public final lu2 f75687e;

    public OpenChannelsRewardedVideoAdResult(int i16, lu2 lu2Var) {
        this.f75686d = i16;
        this.f75687e = lu2Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(this.f75686d);
        lu2 lu2Var = this.f75687e;
        parcel.writeByteArray(lu2Var != null ? lu2Var.toByteArray() : null);
    }
}
