package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u00a2\u0006\u0004\b\u001c\u0010\u001dB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u001c\u0010\u001eJ\u0010\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\t\u0010\u000f\u001a\u00020\u0007H\u00c6\u0003J\u0013\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u00c6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0007H\u00d6\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003R\u0017\u0010\u0010\u001a\u00020\u00078\u0006\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\u00a8\u0006!"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/pay/AppBrandJsApiPayUtils$ProxyMMActivityResultRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "", "getUIAlias", "", "getStartActivityRequestCode", "Landroid/os/Parcel;", "parcel", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "a", "requestId", "Lcom/tencent/mm/plugin/appbrand/jsapi/pay/AppBrandJsApiPayUtils$ProxyMMActivityResultRequest;", "b", "toString", "hashCode", "", "other", "", "equals", "d", "I", "()I", "<init>", "(I)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/pay/b", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandJsApiPayUtils$ProxyMMActivityResultRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final b CREATOR = new b(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int requestId;

    public AppBrandJsApiPayUtils$ProxyMMActivityResultRequest(int i16) {
        this.requestId = i16;
    }

    public static /* synthetic */ AppBrandJsApiPayUtils$ProxyMMActivityResultRequest c(AppBrandJsApiPayUtils$ProxyMMActivityResultRequest appBrandJsApiPayUtils$ProxyMMActivityResultRequest, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = appBrandJsApiPayUtils$ProxyMMActivityResultRequest.requestId;
        }
        return appBrandJsApiPayUtils$ProxyMMActivityResultRequest.b(i16);
    }

    /* renamed from: a, reason: from getter */
    public final int getRequestId() {
        return this.requestId;
    }

    public final AppBrandJsApiPayUtils$ProxyMMActivityResultRequest b(int requestId) {
        return new AppBrandJsApiPayUtils$ProxyMMActivityResultRequest(requestId);
    }

    public final int d() {
        return this.requestId;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AppBrandJsApiPayUtils$ProxyMMActivityResultRequest) && this.requestId == ((AppBrandJsApiPayUtils$ProxyMMActivityResultRequest) other).requestId;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public int getStartActivityRequestCode() {
        return je.a.a(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return AppBrandJsApiPayUtils$ProxyMMActivityResultTask.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public String getUIAlias() {
        return "AppBrandJsApiPayUtils.waitForMMActivityResult";
    }

    public int hashCode() {
        return Integer.hashCode(this.requestId);
    }

    public String toString() {
        return "ProxyMMActivityResultRequest(requestId=" + this.requestId + ')';
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.requestId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppBrandJsApiPayUtils$ProxyMMActivityResultRequest(Parcel parcel) {
        this(parcel.readInt());
        kotlin.jvm.internal.o.g(parcel, "parcel");
    }
}
