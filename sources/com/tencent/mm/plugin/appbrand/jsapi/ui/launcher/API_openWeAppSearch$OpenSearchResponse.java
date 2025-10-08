package com.tencent.mm.plugin.appbrand.jsapi.ui.launcher;

import a71.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$DefaultProcessResult;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/ui/launcher/API_openWeAppSearch$OpenSearchResponse", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$DefaultProcessResult;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class API_openWeAppSearch$OpenSearchResponse extends AppBrandProxyUIProcessTask$DefaultProcessResult {
    public static final Parcelable.Creator<API_openWeAppSearch$OpenSearchResponse> CREATOR = new e();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f78580d;

    public API_openWeAppSearch$OpenSearchResponse(boolean z16) {
        this.f78580d = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$DefaultProcessResult, android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f78580d ? 1 : 0);
    }
}
