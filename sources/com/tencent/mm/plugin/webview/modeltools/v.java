package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.autogen.events.ApduEngineFuncEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
class v implements com.tencent.mm.ipcinvoker.k0 {
    private v() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        NFCIPCHelper$NFCEventTransfer nFCIPCHelper$NFCEventTransfer = (NFCIPCHelper$NFCEventTransfer) obj;
        m2.j("MicroMsg.NFCIPCHelper", "NfcEventInvokeTask invoke process: %s", ((vg0.c) rg0.j1.p().a()).f381488a);
        ApduEngineFuncEvent apduEngineFuncEvent = new ApduEngineFuncEvent();
        int i16 = nFCIPCHelper$NFCEventTransfer.f173176d;
        dl.o oVar = apduEngineFuncEvent.f51321g;
        oVar.f213724a = i16;
        oVar.f213726c = nFCIPCHelper$NFCEventTransfer.f173177e;
        oVar.f213727d = nFCIPCHelper$NFCEventTransfer.f173178f;
        oVar.f213728e = nFCIPCHelper$NFCEventTransfer.f173179g;
        apduEngineFuncEvent.e();
        nFCIPCHelper$NFCEventTransfer.f173180h = apduEngineFuncEvent.f51322h.f213799a;
        return nFCIPCHelper$NFCEventTransfer;
    }
}
