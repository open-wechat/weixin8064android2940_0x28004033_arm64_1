package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\t\b\u0010\u00a2\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\r\u00a2\u0006\u0004\b\u0015\u0010\u0013B\u0011\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0015\u0010\u0018J\u0012\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001b"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/finder/OpenFinderChattingUIProxy$OpenFinderChattingUIRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "Landroid/os/Parcel;", "in", "Loh5/f0;", "readParcel", "dest", "", "flags", "writeToParcel", "", "d", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "reqData", "<init>", "()V", "parcel", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/finder/h1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class OpenFinderChattingUIProxy$OpenFinderChattingUIRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final h1 CREATOR = new h1(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String reqData;

    public OpenFinderChattingUIProxy$OpenFinderChattingUIRequest() {
    }

    /* renamed from: a, reason: from getter */
    public final String getReqData() {
        return this.reqData;
    }

    public final void b(String str) {
        this.reqData = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return OpenFinderChattingUIProxy$FinderChattingUITask.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        this.reqData = in6.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.reqData);
    }

    public OpenFinderChattingUIProxy$OpenFinderChattingUIRequest(String reqData) {
        kotlin.jvm.internal.o.g(reqData, "reqData");
        this.reqData = reqData;
    }

    public OpenFinderChattingUIProxy$OpenFinderChattingUIRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        readParcel(parcel);
    }
}
