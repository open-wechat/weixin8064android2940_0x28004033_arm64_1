package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/ConsumeWCCoinResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "<init>", "()V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/wccoin/f", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class ConsumeWCCoinResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final f CREATOR = new f(null);

    /* renamed from: d */
    public String f78824d;

    /* renamed from: e */
    public String f78825e;

    public ConsumeWCCoinResult() {
        this.f78824d = "";
        this.f78825e = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        this.f78824d = string;
        String string2 = parcel.readString();
        this.f78825e = string2 != null ? string2 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f78824d);
        dest.writeString(this.f78825e);
    }

    public ConsumeWCCoinResult(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f78824d = "";
        this.f78825e = "";
        readParcel(parcel);
    }
}
