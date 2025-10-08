package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/RequestMedicalInsurancePayResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "<init>", "()V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/pay/o2", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class RequestMedicalInsurancePayResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final o2 CREATOR = new o2(null);

    /* renamed from: d */
    public String f77684d;

    /* renamed from: e */
    public JSONObject f77685e;

    public RequestMedicalInsurancePayResult() {
        this.f77684d = "";
        this.f77685e = new JSONObject();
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
        this.f77684d = string;
        String string2 = parcel.readString();
        this.f77685e = string2 == null || string2.length() == 0 ? new JSONObject() : new JSONObject(string2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f77684d);
        JSONObject jSONObject = this.f77685e;
        dest.writeString(jSONObject != null ? jSONObject.toString() : null);
    }

    public RequestMedicalInsurancePayResult(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f77684d = "";
        this.f77685e = new JSONObject();
        readParcel(parcel);
    }
}
