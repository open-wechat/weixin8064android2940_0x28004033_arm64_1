package com.tencent.mm.ui.chatting.component;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

@ym.c(exportInterface = hx4.k1.class)
/* loaded from: classes4.dex */
public final class ng extends a implements hx4.k1 {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        HashMap map = zx4.u0.f448135e;
        Integer numValueOf = Integer.valueOf(map.size());
        ConcurrentHashMap concurrentHashMap = zx4.u0.f448136f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageSearchPreviewManager", "clearCache previewResult size: %d, msgIdToPHashCache size: %d", numValueOf, Integer.valueOf(concurrentHashMap.size()));
        map.clear();
        concurrentHashMap.clear();
        ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new mf5.c(), "WordDetectThread");
        ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0.f237424h.e();
    }
}
