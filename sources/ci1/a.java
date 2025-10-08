package ci1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.ad0;
import gf5.cb0;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import gf5.yc0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import pa0.m4;
import vj.i9;
import vj.k9;
import x74.e;

/* loaded from: classes9.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(gi1.b bVar, vc0 enterScene, e tingItemExt) {
        kb0 kb0VarC;
        yc0 yc0VarC;
        yc0 yc0VarC2;
        cb0 cb0VarB;
        o.g(enterScene, "enterScene");
        o.g(tingItemExt, "tingItemExt");
        if (bVar == null) {
            return;
        }
        enterScene.toString();
        ad0 ad0VarYa = ((m4) ((k9) n0.c(k9.class))).ya(bVar);
        jx jxVarB = null;
        if (ad0VarYa == null || (kb0VarC = ad0VarYa.b()) == null) {
            kb0VarC = (ad0VarYa == null || (yc0VarC = ad0VarYa.c()) == null) ? null : yc0VarC.c();
        }
        m2.e("MicroMsg.TingAudioPanelEventListener", "onAudioHistoryEnterCurrentTask tingPanelPlayInfo.tapeItem?.tingItem is null", null);
        if (!((k8) ((i9) n0.c(i9.class))).Ra() || kb0VarC == null) {
            return;
        }
        i9 i9Var = (i9) n0.c(i9.class);
        if (ad0VarYa != null && (yc0VarC2 = ad0VarYa.c()) != null && (cb0VarB = yc0VarC2.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        ((k8) i9Var).gc(kb0VarC, jxVarB, tingItemExt);
    }
}
