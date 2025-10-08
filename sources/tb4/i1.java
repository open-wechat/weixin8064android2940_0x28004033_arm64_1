package tb4;

import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class i1 implements r0 {

    /* renamed from: a */
    public final /* synthetic */ n1 f363133a;

    public i1(n1 n1Var) {
        this.f363133a = n1Var;
    }

    public void a() {
        n1 n1Var = this.f363133a;
        jb4.b bVar = n1Var.f363228s;
        if (bVar != null) {
            EffectManager effectManager = kb4.g.f288277f;
            kotlin.jvm.internal.o.d(effectManager);
            ra5.y yVar = bVar.f279041c;
            effectManager.n(yVar != null ? yVar.f343884a : 0L);
            com.tencent.mm.plugin.vlog.model.u0 u0Var = n1Var.f363218f;
            n1Var.f363219g.N(u0Var.f165671t.j(), u0Var.f165671t.h());
            jb4.c cVar = n1Var.f363227r;
            cVar.getClass();
            LinkedList linkedList = cVar.f279045a;
            linkedList.remove(bVar);
            int size = linkedList.size();
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ((jb4.b) obj).f279044f = size - i16;
                i16 = i17;
            }
            n1Var.f363225p.v(cVar.a());
            n1Var.f363221i.setShow(true);
        }
        n1Var.f363228s = null;
    }

    public void b() {
        n1 n1Var = this.f363133a;
        n1Var.f363219g.N(n1Var.f363218f.f165671t.j(), n1Var.f363218f.f165671t.h());
        ui3.z.p(n1Var.f363217e, ui3.y.W, null, 2, null);
    }
}
