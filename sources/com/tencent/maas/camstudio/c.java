package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg;
import jr0.z7;

/* loaded from: classes6.dex */
public class c extends MJAIGCBridgeServiceCallback$BaseCallback {

    /* renamed from: a */
    public final a f29432a;

    public c(MJAIGCBridgeService mJAIGCBridgeService, a aVar, boolean z16) {
        super(mJAIGCBridgeService, z16);
        this.f29432a = aVar;
    }

    @Override // com.tencent.maas.camstudio.MJAIGCBridgeServiceCallback$BaseCallback
    public void onInvoke(MJAIGCBridgeService mJAIGCBridgeService, Object obj) {
        MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg.OnQueryArg onQueryArg = (MJAIGCBridgeServiceCallback$MJAIGCBridgeServiceCallbackArg.OnQueryArg) obj;
        a aVar = this.f29432a;
        if (aVar == null || onQueryArg == null) {
            return;
        }
        MJAIGCTaskInfo taskInfo = onQueryArg.taskInfo;
        kr0.e eVar = (kr0.e) aVar;
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        z7 z7Var = (z7) eVar.f293717a.get();
        if (z7Var == null) {
            return;
        }
        eVar.f293720d = kotlinx.coroutines.l.d(z7Var.I, null, null, new kr0.c(taskInfo, z7Var, eVar, null), 3, null);
    }
}
