package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/auth/a2", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final a2 CREATOR = new a2(null);

    /* renamed from: d */
    public String f74889d;

    /* renamed from: e */
    public int f74890e;

    /* renamed from: f */
    public String f74891f;

    public JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse(String requestTicket, int i16, String errMsg) {
        kotlin.jvm.internal.o.g(requestTicket, "requestTicket");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f74889d = requestTicket;
        this.f74890e = i16;
        this.f74891f = errMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.d(parcel);
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        this.f74889d = string;
        this.f74890e = parcel.readInt();
        String string2 = parcel.readString();
        this.f74891f = string2 != null ? string2 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f74889d);
        parcel.writeInt(this.f74890e);
        parcel.writeString(this.f74891f);
    }
}
