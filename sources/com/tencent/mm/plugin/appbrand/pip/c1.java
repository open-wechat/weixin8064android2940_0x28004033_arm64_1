package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/pip/c1;", "Lcom/tencent/mm/plugin/appbrand/pip/f1;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/pip/PipStablePos;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class c1 extends f1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        PipStablePos pipStablePos = (PipStablePos) obj;
        if (pipStablePos == null) {
            m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "SetStablePosTask#invoke, data is null", null);
            return;
        }
        pipStablePos.toString();
        d1 d1Var = (d1) ((b1) ((oh5.n) this.f82363d).getValue());
        d1Var.getClass();
        String appId = pipStablePos.f82326d;
        kotlin.jvm.internal.o.g(appId, "appId");
        Point point = pipStablePos.f82327e;
        kotlin.jvm.internal.o.g(point, "point");
        h21.u uVar = d1Var.f82353a;
        if (uVar != null) {
            String strConcat = appId.concat("#PipStablePos");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(point.x);
            sb6.append(',');
            sb6.append(point.y);
            uVar.x2(strConcat, sb6.toString());
        }
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
