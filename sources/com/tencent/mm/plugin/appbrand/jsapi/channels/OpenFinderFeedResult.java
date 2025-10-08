package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/OpenFinderFeedResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/channels/a1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class OpenFinderFeedResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final a1 CREATOR = new a1(null);

    /* renamed from: d */
    public final l1 f75690d;

    /* renamed from: e */
    public final int f75691e;

    /* renamed from: f */
    public final JSONObject f75692f;

    public OpenFinderFeedResult(l1 resultType, int i16, JSONObject navigateBackInfo) {
        kotlin.jvm.internal.o.g(resultType, "resultType");
        kotlin.jvm.internal.o.g(navigateBackInfo, "navigateBackInfo");
        this.f75690d = resultType;
        this.f75691e = i16;
        this.f75692f = navigateBackInfo;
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
        parcel.writeInt(this.f75690d.f75722d);
        parcel.writeInt(this.f75691e);
        parcel.writeString(this.f75692f.toString());
    }
}
