package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.x8;

@ve0.a
/* loaded from: classes9.dex */
public class n2 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, final com.tencent.mm.ipcinvoker.r rVar) {
        String string = ((Bundle) obj).getString("url");
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).ga(string, new vt2.f1() { // from class: com.tencent.mm.plugin.game.luggage.jsapi.n2$$a
            @Override // vt2.f1
            public final void a(vt2.e1 e1Var) {
                com.tencent.mm.ipcinvoker.r rVar2 = rVar;
                if (e1Var == null || x8.K0(e1Var.f386063a) || x8.K0(e1Var.f386064b) || (com.tencent.mm.plugin.game.commlib.i.l() != null && com.tencent.mm.plugin.game.commlib.i.l().f386838d.contains(e1Var.f386063a))) {
                    rVar2.a(null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("appId", e1Var.f386063a);
                bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, e1Var.f386064b);
                rVar2.a(bundle);
            }
        });
    }
}
