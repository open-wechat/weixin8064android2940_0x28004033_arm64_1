package com.tencent.mm.plugin.appbrand.jsapi.webview.bwc;

import android.os.Parcel;
import c81.a1;
import c81.b1;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.ipc.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0011\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\r\u00a2\u0006\u0004\b\u0015\u0010\u0013B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016R\"\u0010\u0014\u001a\u00020\r8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0019"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLWebViewWithBWC$OpenSearchRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "Loh5/f0;", "readParcel", "dest", "", "flags", "writeToParcel", "", "d", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "query", "<init>", "(Landroid/os/Parcel;)V", "CREATOR", "c81/a1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class HTMLWebViewWithBWC$OpenSearchRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final a1 CREATOR = new a1(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String query;

    public HTMLWebViewWithBWC$OpenSearchRequest(String query) {
        o.g(query, "query");
        this.query = query;
    }

    /* renamed from: a, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public final void b(String str) {
        o.g(str, "<set-?>");
        this.query = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends v> getTaskClass() {
        return b1.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        o.d(string);
        this.query = string;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeString(this.query);
    }

    public HTMLWebViewWithBWC$OpenSearchRequest(Parcel parcel) {
        o.g(parcel, "parcel");
        this.query = "";
        readParcel(parcel);
    }
}
