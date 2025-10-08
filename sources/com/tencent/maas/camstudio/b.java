package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg;
import jr0.z7;

/* loaded from: classes6.dex */
public class b extends MJAIGCBridgeServiceCallback$BaseCallback {

    /* renamed from: a */
    public final a f29431a;

    public b(MJAIGCBridgeService mJAIGCBridgeService, a aVar, boolean z16) {
        super(mJAIGCBridgeService, z16);
        this.f29431a = aVar;
    }

    @Override // com.tencent.maas.camstudio.MJAIGCBridgeServiceCallback$BaseCallback
    public void onInvoke(MJAIGCBridgeService mJAIGCBridgeService, Object obj) {
        MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg.OnCancelArg onCancelArg = (MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg.OnCancelArg) obj;
        a aVar = this.f29431a;
        if (aVar == null || onCancelArg == null) {
            return;
        }
        MJAIGCTaskInfo taskInfo = onCancelArg.taskInfo;
        kr0.e eVar = (kr0.e) aVar;
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        z7 z7Var = (z7) eVar.f293717a.get();
        if (z7Var == null) {
            return;
        }
        eVar.f293721e = kotlinx.coroutines.l.d(z7Var.I, null, null, new kr0.b(taskInfo, z7Var, null), 3, null);
    }
}
