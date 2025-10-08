package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCDNBridgeServiceCallback$MJCDNBridgeServiceCallbackArg;

/* loaded from: classes15.dex */
public class j extends MJCDNBridgeServiceCallback$BaseCallback {

    /* renamed from: a */
    public final i f29466a;

    public j(MJCDNBridgeService mJCDNBridgeService, i iVar, boolean z16) {
        super(mJCDNBridgeService, z16);
        this.f29466a = iVar;
    }

    @Override // com.tencent.maas.camstudio.MJCDNBridgeServiceCallback$BaseCallback
    public void onInvoke(MJCDNBridgeService mJCDNBridgeService, Object obj) {
        MJCDNBridgeServiceCallback$MJCDNBridgeServiceCallbackArg.OnBeginDownloadArg onBeginDownloadArg = (MJCDNBridgeServiceCallback$MJCDNBridgeServiceCallbackArg.OnBeginDownloadArg) obj;
        i iVar = this.f29466a;
        if (iVar == null || onBeginDownloadArg == null) {
            return;
        }
        iVar.b(onBeginDownloadArg.request);
    }
}
