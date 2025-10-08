package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.modelbase.c3;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class p0 {

    /* renamed from: a */
    public static o0 f91938a;

    /* renamed from: b */
    public static m0 f91939b;

    public static m0 a() {
        if (f91939b == null) {
            com.tencent.mm.plugin.game.commlib.l lVar = (com.tencent.mm.plugin.game.commlib.l) ((qu2.e) bv4.n0.c(qu2.e.class));
            byte[] bArrG0 = lVar.aa() == null ? null : lVar.aa().G0("pb_appinfo");
            if (bArrG0 != null) {
                f91939b = new m0(bArrG0);
            }
            f91939b = f91939b;
        }
        return f91939b;
    }

    public static void b(LinkedList linkedList, o0 o0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        js1.a aVar = new js1.a();
        aVar.f283838d = linkedList;
        aVar.f283840f = true;
        lVar.f66574a = aVar;
        lVar.f66575b = new js1.b();
        lVar.f66576c = "/cgi-bin/mmgame-bin/batchgetappdownloadinfo";
        lVar.f66577d = 2560;
        f91938a = o0Var;
        c3.d(lVar.a(), new n0(), false);
    }
}
