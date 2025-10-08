package com.tencent.mm.plugin.appbrand.custom_loading;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import ge.n;
import k21.p;
import k21.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/custom_loading/CustomLoadingUtil$NeedHistoryListMessage", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CustomLoadingUtil$NeedHistoryListMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<CustomLoadingUtil$NeedHistoryListMessage> CREATOR = new p();

    /* renamed from: e, reason: collision with root package name */
    public final String f73133e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomLoadingUtil$NeedHistoryListMessage(String appId) {
        super(appId);
        o.g(appId, "appId");
        this.f73133e = appId;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF73133e() {
        return this.f73133e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        ((t0) t0.f344539d).B(new q(runtime));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f73133e);
    }
}
