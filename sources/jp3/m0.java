package jp3;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.t2;
import h90.h1;
import ht4.y0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class m0 implements t2 {
    @Override // com.tencent.mm.storage.t2
    public void g(int i16, y0 y0Var, Object obj) {
        bv4.m mVarC = bv4.n0.c(h1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ug0.o oVar = (ug0.o) mVarC;
        if (!ug0.g.class.isAssignableFrom(j90.a.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(j90.a.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        j90.a aVar = (j90.a) ((ug0.g) c1VarA);
        if (rg0.j1.a()) {
            CopyOnWriteArrayList copyOnWriteArrayList = aVar.f278645f;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Object objL = rg0.j1.u().d().l(7, null);
            Integer num = objL instanceof Integer ? (Integer) objL : null;
            boolean z16 = !(num != null && (num.intValue() & 2) == 0);
            m2.j("MicroMsg.SettingsEmailFSC", "notifyUserInfoStatusChanged verified : " + z16, null);
            if (z16 && a3.q()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    vp3.b bVar = (vp3.b) ((j90.d) it.next());
                    if (z16) {
                        vp3.c cVar = bVar.f385367a;
                        if (!cVar.f385368d) {
                            cVar.f385368d = true;
                            cVar.I3();
                            zs4.b.g(new vp3.a(cVar));
                        }
                    } else {
                        bVar.getClass();
                    }
                }
            }
        }
    }
}
