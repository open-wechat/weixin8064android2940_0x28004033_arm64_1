package dv0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import tq4.nh;
import wq4.b20;
import wq4.b4;
import wq4.c20;
import wq4.nh5;
import wq4.oh5;
import wq4.qk4;

/* loaded from: classes11.dex */
public class l2 implements d4 {

    /* renamed from: d */
    public int f216374d;

    /* renamed from: e */
    public final /* synthetic */ m2 f216375e;

    public l2(m2 m2Var) {
        this.f216375e = m2Var;
        this.f216374d = m2Var.f216382d;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = this.f216374d;
        if (i16 <= 0) {
            return false;
        }
        this.f216374d = i16 - 1;
        nh nhVar = new nh();
        nhVar.f366640a.f408359e = new c20();
        int iQ = x8.Q(this.f216375e.f216383e, 1);
        for (int i17 = 0; i17 < iQ; i17++) {
            ArrayList arrayList = n2.f216389a;
            b4 b4Var = (b4) arrayList.get(x8.Q(arrayList.size() - 1, 0));
            oh5 oh5Var = new oh5();
            ArrayList arrayList2 = n2.f216390b;
            oh5Var.f406577d = ((d3) arrayList2.get(x8.Q(arrayList2.size() - 1, 0))).h1();
            oh5Var.f406578e = true;
            b4Var.f395284e = oh5Var;
            b4Var.f395291o = (int) x8.i1();
            b4Var.f395294r = Math.abs(((int) System.currentTimeMillis()) % 10000000);
            try {
                b20 b20Var = new b20();
                nh5 nh5Var = new nh5();
                b20Var.f395257e = nh5Var;
                nh5Var.d(b4Var.toByteArray());
                b20Var.f395256d = 5;
                nhVar.f366640a.f408359e.f396095e.add(b20Var);
                nhVar.f366640a.f408359e.f396094d++;
                nhVar.f366640a.f408359e.f396095e.size();
                String str = b4Var.f395284e.f406577d;
            } catch (Exception e16) {
                e16.getMessage();
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TestSyncAddMsg", e16, "", new Object[0]);
            }
        }
        qk4 qk4Var = nhVar.f366640a;
        qk4Var.f408360f = 0;
        qk4Var.f408361g = yy0.j1.a(e2.f216291a.a());
        qk4 qk4Var2 = nhVar.f366640a;
        qk4Var2.f408358d = 0;
        qk4Var2.f408362h = 0;
        y1.aa().g(nhVar, 0, com.tencent.mm.booter.w1.e());
        return true;
    }
}
