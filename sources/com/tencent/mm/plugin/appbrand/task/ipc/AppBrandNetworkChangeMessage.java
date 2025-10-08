package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l7;
import com.tencent.mm.plugin.appbrand.networking.d0;
import com.tencent.mm.plugin.appbrand.networking.h0;
import ge.n;
import hc1.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandNetworkChangeMessage;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandNetworkChangeMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<AppBrandNetworkChangeMessage> CREATOR = new k();

    /* renamed from: e, reason: collision with root package name */
    public final String f83846e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandNetworkChangeMessage(String appId) {
        super(appId);
        o.g(appId, "appId");
        this.f83846e = appId;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF83846e() {
        return this.f83846e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        d0 d0Var = (d0) ((l7) runtime.R2).f79359a.i1(d0.class);
        if (d0Var instanceof h0) {
            ((h0) d0Var).a();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83846e);
    }
}
