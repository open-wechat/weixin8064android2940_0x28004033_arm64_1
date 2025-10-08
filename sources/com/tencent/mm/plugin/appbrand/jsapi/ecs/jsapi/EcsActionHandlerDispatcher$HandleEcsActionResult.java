package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/EcsActionHandlerDispatcher$HandleEcsActionResult", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/b", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class EcsActionHandlerDispatcher$HandleEcsActionResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final b CREATOR = new b(null);

    /* renamed from: d */
    public int f76049d;

    /* renamed from: e */
    public String f76050e;

    public EcsActionHandlerDispatcher$HandleEcsActionResult(int i16, String str) {
        this.f76049d = i16;
        this.f76050e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f76049d = parcel.readInt();
        this.f76050e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f76049d);
        dest.writeString(this.f76050e);
    }

    public EcsActionHandlerDispatcher$HandleEcsActionResult(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        readParcel(parcel);
    }
}
