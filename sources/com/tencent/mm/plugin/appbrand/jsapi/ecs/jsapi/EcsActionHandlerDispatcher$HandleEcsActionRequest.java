package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u001b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010\u00a8\u0006\u001a"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/EcsActionHandlerDispatcher$HandleEcsActionRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "describeContents", "", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "paramsJsonStr", "e", "a", "envDataJsonStr", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/a", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class EcsActionHandlerDispatcher$HandleEcsActionRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final a CREATOR = new a(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String paramsJsonStr;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String envDataJsonStr;

    public EcsActionHandlerDispatcher$HandleEcsActionRequest(String str, String str2) {
        this.paramsJsonStr = str;
        this.envDataJsonStr = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getEnvDataJsonStr() {
        return this.envDataJsonStr;
    }

    /* renamed from: b, reason: from getter */
    public final String getParamsJsonStr() {
        return this.paramsJsonStr;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return d.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.paramsJsonStr);
        parcel.writeString(this.envDataJsonStr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EcsActionHandlerDispatcher$HandleEcsActionRequest(Parcel parcel) {
        this(parcel.readString(), parcel.readString());
        kotlin.jvm.internal.o.g(parcel, "parcel");
    }
}
