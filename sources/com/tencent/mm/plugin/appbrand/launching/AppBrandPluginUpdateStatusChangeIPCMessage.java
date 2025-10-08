package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/AppBrandPluginUpdateStatusChangeIPCMessage;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "com/tencent/mm/plugin/appbrand/launching/h0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandPluginUpdateStatusChangeIPCMessage extends LuggageClientProcessMessage<com.tencent.mm.plugin.appbrand.k6> {

    /* renamed from: e, reason: collision with root package name */
    public final String f79485e;

    /* renamed from: f, reason: collision with root package name */
    public final String f79486f;

    /* renamed from: g, reason: collision with root package name */
    public final b71.j f79487g;

    /* renamed from: h, reason: collision with root package name */
    public final String f79488h;

    /* renamed from: i, reason: collision with root package name */
    public final int f79489i;

    /* renamed from: m, reason: collision with root package name */
    public final String f79490m;

    /* renamed from: n, reason: collision with root package name */
    public static final h0 f79484n = new h0(null);
    public static final Parcelable.Creator<AppBrandPluginUpdateStatusChangeIPCMessage> CREATOR = new i0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandPluginUpdateStatusChangeIPCMessage(String appId, String instanceId, b71.j state, String pluginAppId, int i16, String str) {
        super(appId);
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(pluginAppId, "pluginAppId");
        this.f79485e = appId;
        this.f79486f = instanceId;
        this.f79487g = state;
        this.f79488h = pluginAppId;
        this.f79489i = i16;
        this.f79490m = str;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF79485e() {
        return this.f79485e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(ge.n nVar) {
        com.tencent.mm.plugin.appbrand.k6 runtime = (com.tencent.mm.plugin.appbrand.k6) nVar;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        String str = this.f79486f;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = runtime.a0();
        boolean zC = ym5.l.c(str, appBrandInitConfigWCA0 != null ? appBrandInitConfigWCA0.f28808w : null);
        StringBuilder sb6 = new StringBuilder("runInLuggageProcess, appId:");
        sb6.append(runtime.f70470m);
        sb6.append(", this.instanceId:");
        sb6.append(this.f79486f);
        sb6.append(", runtime.instanceId:");
        AppBrandInitConfigWC appBrandInitConfigWCA02 = runtime.a0();
        sb6.append(appBrandInitConfigWCA02 != null ? appBrandInitConfigWCA02.f28808w : null);
        sb6.append(", proceed:");
        sb6.append(zC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage", sb6.toString(), null);
        if (zC) {
            runtime.e1(new j0(runtime, this));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f79485e);
        out.writeString(this.f79486f);
        b71.j jVar = this.f79487g;
        kotlin.jvm.internal.o.g(jVar, "<this>");
        out.writeInt(jVar.ordinal());
        out.writeString(this.f79488h);
        out.writeInt(this.f79489i);
        out.writeString(this.f79490m);
    }
}
