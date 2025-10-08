package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79811d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandPluginUpdateStatusChangeIPCMessage f79812e;

    public j0(com.tencent.mm.plugin.appbrand.k6 k6Var, AppBrandPluginUpdateStatusChangeIPCMessage appBrandPluginUpdateStatusChangeIPCMessage) {
        this.f79811d = k6Var;
        this.f79812e = appBrandPluginUpdateStatusChangeIPCMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f79811d.f70473p;
        AppBrandPluginUpdateStatusChangeIPCMessage appBrandPluginUpdateStatusChangeIPCMessage = this.f79812e;
        b71.j state = appBrandPluginUpdateStatusChangeIPCMessage.f79487g;
        String pluginAppId = appBrandPluginUpdateStatusChangeIPCMessage.f79488h;
        int i16 = appBrandPluginUpdateStatusChangeIPCMessage.f79489i;
        String str = appBrandPluginUpdateStatusChangeIPCMessage.f79490m;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(pluginAppId, "pluginAppId");
        if (c0Var == null) {
            return;
        }
        b71.g gVar = new b71.g();
        gVar.s("pluginAppid", pluginAppId);
        gVar.s("state", state.f12854d);
        gVar.s("appVersion", Integer.valueOf(i16));
        gVar.s("customVersion", str);
        gVar.u(c0Var);
        gVar.m();
    }
}
