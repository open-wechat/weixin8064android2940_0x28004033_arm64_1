package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0012\u0010\u0014J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0017"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/channels/mbjsapi/JsApiOpenChannelsActivityMB$EnterChannelActivityRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/jsapi/channels/mbjsapi/d;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "", "d", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "extInfoWrapper", "<init>", "(Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/channels/mbjsapi/a", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiOpenChannelsActivityMB$EnterChannelActivityRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final a CREATOR = new a(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String extInfoWrapper;

    public JsApiOpenChannelsActivityMB$EnterChannelActivityRequest(String extInfoWrapper) {
        o.g(extInfoWrapper, "extInfoWrapper");
        this.extInfoWrapper = extInfoWrapper;
    }

    /* renamed from: a, reason: from getter */
    public final String getExtInfoWrapper() {
        return this.extInfoWrapper;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<d> getTaskClass() {
        return d.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.extInfoWrapper);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsApiOpenChannelsActivityMB$EnterChannelActivityRequest(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        this(string == null ? "" : string);
    }
}
