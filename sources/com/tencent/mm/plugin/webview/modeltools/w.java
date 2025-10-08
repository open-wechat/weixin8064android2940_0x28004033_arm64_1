package com.tencent.mm.plugin.webview.modeltools;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ApduEngineFuncEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public abstract class w {
    public static void a(ApduEngineFuncEvent apduEngineFuncEvent) {
        Bundle bundle;
        m2.j("MicroMsg.NFCIPCHelper", "nfcInvokeAsResult actionCode: %d", Integer.valueOf(apduEngineFuncEvent.f51321g.f213724a));
        try {
            NFCIPCHelper$NFCEventTransfer nFCIPCHelper$NFCEventTransfer = (NFCIPCHelper$NFCEventTransfer) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182651c, new NFCIPCHelper$NFCEventTransfer(apduEngineFuncEvent), v.class);
            if (nFCIPCHelper$NFCEventTransfer == null || (bundle = nFCIPCHelper$NFCEventTransfer.f173180h) == null) {
                m2.e("MicroMsg.NFCIPCHelper", "nfcInvokeAsResult error", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX, 0);
            } else {
                apduEngineFuncEvent.f51322h.f213799a = bundle;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.NFCIPCHelper", e16, "nfcInvokeAsResult exception", new Object[0]);
            m2.e("MicroMsg.NFCIPCHelper", "nfcInvokeAsResult error", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX, 0);
        }
    }
}
