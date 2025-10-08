package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiStartBindPhone$BindPhoneResult", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/biz/p0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class JsApiStartBindPhone$BindPhoneResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final p0 CREATOR = new p0(null);

    /* renamed from: d */
    public final int f75461d;

    /* renamed from: e */
    public final int f75462e;

    public JsApiStartBindPhone$BindPhoneResult(int i16, int i17) {
        this.f75461d = i16;
        this.f75462e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f75461d);
        dest.writeInt(this.f75462e);
    }
}
