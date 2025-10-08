package s72;

import com.tencent.mm.plugin.finder.feed.jf;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import wq4.ej1;
import wq4.ns1;
import wq4.th1;
import wq4.v61;
import wq4.w61;

/* loaded from: classes3.dex */
public final class c2 extends u42.c implements u42.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.h
    public void x3(v61 resp) {
        pp2.b7 liveFeedDecorator;
        th1 th1Var;
        ej1 ej1Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        v42.e eVar = (v42.e) B3(v42.e.class);
        pp2.k4 k4VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = k4VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) k4VarN3 : null;
        if (finderLivePlayView == null || (liveFeedDecorator = finderLivePlayView.getLiveFeedDecorator()) == null) {
            return;
        }
        qf qfVar = (qf) liveFeedDecorator;
        jf jfVar = qfVar.f102969j;
        jfVar.getClass();
        jfVar.K = resp;
        ns1 ns1Var = (ns1) resp.getCustom(4);
        if (ns1Var != null) {
        }
        v61 v61Var = jfVar.K;
        if (v61Var != null && (ej1Var = (ej1) v61Var.getCustom(68)) != null) {
            jfVar.f101210l = ah0.v.z(ej1Var.getLong(0), 16384);
        }
        w61 w61Var = (w61) resp.getCustom(85);
        if (w61Var == null || (th1Var = (th1) w61Var.getCustom(6)) == null) {
            return;
        }
        qfVar.f102975p = th1Var;
        xd2.p pVar = (xd2.p) qfVar.f102976q.get(qfVar.f102966g.f329396a);
        if (pVar != null) {
            pVar.f422736r = qfVar.f102975p;
        }
        qfVar.r(true);
    }
}
