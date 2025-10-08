package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCDNBridgeServiceCallback$MJCDNBridgeServiceCallbackArg;

/* loaded from: classes15.dex */
public class k extends MJCDNBridgeServiceCallback$BaseCallback {

    /* renamed from: a */
    public final i f29468a;

    public k(MJCDNBridgeService mJCDNBridgeService, i iVar, boolean z16) {
        super(mJCDNBridgeService, z16);
        this.f29468a = iVar;
    }

    @Override // com.tencent.maas.camstudio.MJCDNBridgeServiceCallback$BaseCallback
    public void onInvoke(MJCDNBridgeService mJCDNBridgeService, Object obj) {
        MJCDNBridgeServiceCallback$MJCDNBridgeServiceCallbackArg.OnBeginUploadArg onBeginUploadArg = (MJCDNBridgeServiceCallback$MJCDNBridgeServiceCallbackArg.OnBeginUploadArg) obj;
        i iVar = this.f29468a;
        if (iVar == null || onBeginUploadArg == null) {
            return;
        }
        iVar.c(onBeginUploadArg.request);
    }
}
