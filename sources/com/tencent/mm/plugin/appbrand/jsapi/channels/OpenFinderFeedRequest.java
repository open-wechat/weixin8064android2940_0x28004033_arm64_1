package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0014\u0010\u0016J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/OpenFinderFeedRequest;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/jsapi/channels/e1;", "getTaskClass", "", "oneShotForeground", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "Lorg/json/JSONObject;", "d", "Lorg/json/JSONObject;", "a", "()Lorg/json/JSONObject;", "extInfoWrapper", "<init>", "(Lorg/json/JSONObject;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/channels/z0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class OpenFinderFeedRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final z0 CREATOR = new z0(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final JSONObject extInfoWrapper;

    public OpenFinderFeedRequest(JSONObject extInfoWrapper) {
        kotlin.jvm.internal.o.g(extInfoWrapper, "extInfoWrapper");
        this.extInfoWrapper = extInfoWrapper;
    }

    /* renamed from: a, reason: from getter */
    public final JSONObject getExtInfoWrapper() {
        return this.extInfoWrapper;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<e1> getTaskClass() {
        return e1.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean oneShotForeground() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.extInfoWrapper.toString());
    }

    public OpenFinderFeedRequest(Parcel parcel) {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string != null) {
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "OpenFinderFeedRequest#<init>, create JSONObject fail for " + string + " since " + e16, null);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this(jSONObject);
    }
}
