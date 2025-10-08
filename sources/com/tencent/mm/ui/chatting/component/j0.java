package com.tencent.mm.ui.chatting.component;

import java.util.LinkedHashSet;
import java.util.Set;
import wq4.fo5;
import wq4.go5;

@ym.c(exportInterface = hx4.h.class)
/* loaded from: classes7.dex */
public final class j0 extends a implements hx4.h {

    /* renamed from: e */
    public final Set f187560e = new LinkedHashSet();

    @Override // ym.d
    public void X() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsComponent", "onFinish", null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        Set set = this.f187560e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsComponent", "onChattingInit %s, exposedMsgs: %d", this, Integer.valueOf(set.size()));
        set.clear();
    }

    public final boolean i0() {
        if (!((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).sa()) {
            return false;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f186947d.v(), true);
        if ((d3VarN == null || d3VarN.p2()) ? false : true) {
            return false;
        }
        return ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).fa(this.f186947d.v());
    }

    public boolean j0() {
        Boolean booleanExtra = this.f186947d.f315264l.getBooleanExtra("key_brand_ecs_template_msg", false);
        kotlin.jvm.internal.o.f(booleanExtra, "getBooleanExtra(...)");
        return booleanExtra.booleanValue();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsComponent", "onChattingResume, username: ".concat(this.f186947d.v()), null);
            iu.j jVar = (iu.j) bv4.n0.c(iu.j.class);
            String strV = this.f186947d.v();
            gu.g2 g2Var = (gu.g2) jVar;
            g2Var.getClass();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            fo5 fo5Var = new fo5();
            fo5Var.f399257d = strV;
            fo5Var.f399258e = 1;
            lVar.f66574a = fo5Var;
            lVar.f66575b = new go5();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/serviceuseractionreport";
            lVar.f66577d = 28908;
            com.tencent.mm.modelbase.c3.d(lVar.a(), new gu.f2(g2Var), false);
            iu.i iVar = (iu.i) bv4.n0.c(iu.i.class);
            String strV2 = this.f186947d.v();
            ((gu.t0) iVar).getClass();
            if (gu.r.f256012a.f()) {
                rj.l lVar2 = vu.q.f386171a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsPrivateNoticeMsgLogic", "inChatting", null);
                vu.q.f386172b.put(strV2, Boolean.TRUE);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (j0()) {
            ah0.v.J(null, i0.f187521d);
            return;
        }
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsComponent", "onChattingPause, username: ".concat(this.f186947d.v()), null);
            iu.i iVar = (iu.i) bv4.n0.c(iu.i.class);
            String strV = this.f186947d.v();
            ((gu.t0) iVar).getClass();
            if (gu.r.f256012a.f()) {
                rj.l lVar = vu.q.f386171a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsPrivateNoticeMsgLogic", "outChatting", null);
                vu.q.f386172b.remove(strV);
            }
        }
    }
}
