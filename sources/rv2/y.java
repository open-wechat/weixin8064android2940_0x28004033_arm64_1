package rv2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class y implements c3 {

    /* renamed from: a */
    public final /* synthetic */ LinkedList f350020a;

    /* renamed from: b */
    public final /* synthetic */ z f350021b;

    public y(z zVar, LinkedList linkedList) {
        this.f350021b = zVar;
        this.f350020a = linkedList;
    }

    public void a(boolean z16) {
        z zVar = this.f350021b;
        d3 d3Var = (d3) zVar.f350036h.f349782d.remove(zVar.f350033e.field_taskId);
        if (d3Var != null) {
            d3Var.d();
        }
        if (!z16) {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().S0(zVar.f350033e.field_taskId, 1);
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().e1(zVar.f350033e.field_taskId, 1);
            zVar.f350036h.fa(zVar.f350033e.field_taskId, -1);
        } else {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().S0(zVar.f350033e.field_taskId, 2);
            d0 d0Var = zVar.f350036h;
            x xVar = zVar.f350033e;
            d0Var.Ba(xVar.field_taskId, xVar.field_publishSource, this.f350020a, xVar.field_BusinessData, xVar.field_sourceSceneId, zVar.f350035g);
        }
    }
}
