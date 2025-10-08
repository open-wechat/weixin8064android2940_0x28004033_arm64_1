package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0012\u0010\u0014J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/DoPublishTextStatusRequest;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f1;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "Lcom/tencent/mm/plugin/appbrand/jsapi/PublishTextStatusParams;", "d", "Lcom/tencent/mm/plugin/appbrand/jsapi/PublishTextStatusParams;", "a", "()Lcom/tencent/mm/plugin/appbrand/jsapi/PublishTextStatusParams;", "publishTextStatusParams", "<init>", "(Lcom/tencent/mm/plugin/appbrand/jsapi/PublishTextStatusParams;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/d1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class DoPublishTextStatusRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final d1 CREATOR = new d1(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PublishTextStatusParams publishTextStatusParams;

    public DoPublishTextStatusRequest(PublishTextStatusParams publishTextStatusParams) {
        kotlin.jvm.internal.o.g(publishTextStatusParams, "publishTextStatusParams");
        this.publishTextStatusParams = publishTextStatusParams;
    }

    /* renamed from: a, reason: from getter */
    public final PublishTextStatusParams getPublishTextStatusParams() {
        return this.publishTextStatusParams;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<f1> getTaskClass() {
        return f1.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeParcelable(this.publishTextStatusParams, i16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DoPublishTextStatusRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        PublishTextStatusParams publishTextStatusParams = (PublishTextStatusParams) parcel.readParcelable(DoPublishTextStatusRequest.class.getClassLoader());
        this(publishTextStatusParams == null ? new PublishTextStatusParams("", "") : publishTextStatusParams);
    }
}
