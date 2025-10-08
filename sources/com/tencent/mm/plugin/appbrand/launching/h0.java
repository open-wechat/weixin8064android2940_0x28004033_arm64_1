package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String instanceId, b71.j state, String pluginAppId, int i16, String str) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(pluginAppId, "pluginAppId");
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            throw new IllegalStateException("Must be invoked in mm process!".toString());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage", "dispatch onPluginUpdateStatusChange(state:" + state + ", pluginAppId:" + pluginAppId + "), instanceId:" + instanceId + ", invoke", null);
        x2 x2VarJ = x2.j(instanceId);
        if (x2VarJ == null) {
            return b(instanceId, state, pluginAppId, i16, str);
        }
        if (!ym5.l.e(pluginAppId)) {
            synchronized (x2VarJ.Z) {
                x2VarJ.Z.addLast(new sa(state, pluginAppId, i16, str));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage", "dispatch onPluginUpdateStatusChange(state:" + state + ", pluginAppId:" + pluginAppId + "), instanceId:" + instanceId + ", stash in AppLaunchPrepareProcess", null);
        return true;
    }

    public final boolean b(String instanceId, b71.j state, String pluginAppId, int i16, String str) {
        String str2;
        Object[] objArr;
        Object next;
        com.tencent.luggage.sdk.processes.s sVar;
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(pluginAppId, "pluginAppId");
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            throw new IllegalStateException("Must be invoked in mm process!".toString());
        }
        try {
            com.tencent.mm.plugin.appbrand.task.s0 s0VarA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
            try {
                Iterator it = s0VarA.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(instanceId, ((com.tencent.luggage.sdk.processes.s) next).f29207h)) {
                        break;
                    }
                }
                sVar = (com.tencent.luggage.sdk.processes.s) next;
            } catch (com.tencent.luggage.sdk.processes.y e16) {
                e = e16;
                str2 = "MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage";
                objArr = null;
            }
            if (sVar == null) {
                str2 = "MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage";
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.e(str2, "dispatch onPluginUpdateStatusChange(state:" + state + ", pluginAppId:" + pluginAppId + "), instanceId:" + instanceId + ", no app records found", objArr);
                return false;
            }
            objArr = null;
            try {
                com.tencent.luggage.sdk.processes.h.q(s0VarA.f(sVar), new AppBrandPluginUpdateStatusChangeIPCMessage(sVar.f29200a, instanceId, state, pluginAppId, i16, str), null, 2, null);
                str2 = "MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage";
                try {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "dispatch onPluginUpdateStatusChange(state:" + state + ", pluginAppId:" + pluginAppId + "), instanceId:" + instanceId + ", by ProcessesManager", null);
                    return true;
                } catch (com.tencent.luggage.sdk.processes.y e17) {
                    e = e17;
                    com.tencent.mm.sdk.platformtools.m2.n(str2, e, "caught exception", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "dispatch onPluginUpdateStatusChange(state:" + state + ", pluginAppId:" + pluginAppId + "), instanceId:" + instanceId + ", no app records found", objArr);
                    return false;
                }
            } catch (com.tencent.luggage.sdk.processes.y e18) {
                e = e18;
                str2 = "MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage";
            }
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPluginUpdateStatusChangeIPCMessage", "dispatch onPluginUpdateStatusChange(state:" + state + ", pluginAppId:" + pluginAppId + "), instanceId:" + instanceId + ", get exception:" + e19, null);
            return false;
        }
    }
}
