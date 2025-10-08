package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg;
import jr0.z7;

/* loaded from: classes6.dex */
public class d extends MJAIGCBridgeServiceCallback$BaseCallback {

    /* renamed from: a */
    public final a f29433a;

    public d(MJAIGCBridgeService mJAIGCBridgeService, a aVar, boolean z16) {
        super(mJAIGCBridgeService, z16);
        this.f29433a = aVar;
    }

    @Override // com.tencent.maas.camstudio.MJAIGCBridgeServiceCallback$BaseCallback
    public void onInvoke(MJAIGCBridgeService mJAIGCBridgeService, Object obj) {
        MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg.OnSubmitArg onSubmitArg = (MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg.OnSubmitArg) obj;
        a aVar = this.f29433a;
        if (aVar == null || onSubmitArg == null) {
            return;
        }
        MJAIGCSubmitRequest request = onSubmitArg.request;
        kr0.e eVar = (kr0.e) aVar;
        kotlin.jvm.internal.o.g(request, "request");
        z7 z7Var = (z7) eVar.f293717a.get();
        if (z7Var == null) {
            return;
        }
        eVar.f293719c = kotlinx.coroutines.l.d(z7Var.I, null, null, new kr0.d(request, z7Var, eVar, null), 3, null);
    }
}
