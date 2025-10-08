package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
final class b4 implements com.tencent.mm.ipcinvoker.j {
    private b4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        BallInfo info = (BallInfo) obj;
        g gVar = g.f87734a;
        kotlin.jvm.internal.o.g(info, "info");
        String strB = gVar.b(info);
        String strE = info.e();
        kotlin.jvm.internal.o.f(strE, "generateHashKey(...)");
        String strA = gVar.a(strE);
        if (w6.k(strB)) {
            if (w6.k(strA)) {
                w6.h(strA);
            }
            w6.x(strB, strA);
        }
        rVar.a(IPCVoid.f64407d);
    }
}
