package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/ShowWCCoinFirstBuyCoinTipsResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "<init>", "()V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/wccoin/a0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class ShowWCCoinFirstBuyCoinTipsResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final a0 CREATOR = new a0(null);

    /* renamed from: d */
    public String f78829d;

    public ShowWCCoinFirstBuyCoinTipsResult() {
        this.f78829d = "";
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
        this.f78829d = string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f78829d);
    }

    public ShowWCCoinFirstBuyCoinTipsResult(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f78829d = "";
        readParcel(parcel);
    }
}
