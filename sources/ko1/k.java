package ko1;

import com.tencent.mm.app.f7;
import com.tencent.wcdb.support.CancellationSignal;
import dz0.ua;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import nt0.g9;
import nt0.g9$$a;
import nt0.kc;
import nt0.o7;
import vj.a8;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CancellationSignal f292109d;

    /* renamed from: e */
    public final /* synthetic */ o7 f292110e;

    public k(CancellationSignal cancellationSignal, o7 o7Var) {
        this.f292109d = cancellationSignal;
        this.f292110e = o7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        CancellationSignal cancellationSignal = this.f292109d;
        ho1.l0.f(1, cancellationSignal);
        List listQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().q(null);
        ArrayList arrayList = (ArrayList) listQ;
        if (arrayList.size() > 0) {
            List listE = nt0.q1.e(listQ);
            if (listE != null) {
                ArrayList arrayList2 = (ArrayList) listE;
                int size = arrayList2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    Object obj = arrayList2.get(i16);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    if (((Boolean) obj).booleanValue()) {
                        qo4.q1 q1VarA = hp3.g.a();
                        String str = (String) arrayList.get(i16);
                        ((f7) q1VarA).getClass();
                        com.tencent.mm.modelgetchatroommsg.f.d().b(str);
                    }
                }
            }
            int size2 = arrayList.size();
            for (int i17 = 0; i17 < size2; i17++) {
                a8 a8Var = (a8) bv4.n0.c(a8.class);
                Object obj2 = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                ((ua) a8Var).da((String) obj2);
            }
        }
        ((hm.k0) ((r53.s3) bv4.n0.c(r53.s3.class))).da();
        o7 o7Var = this.f292110e;
        Map map = g9.f314231b;
        ((rd5.t0) rd5.t0.f344539d).a(new g9$$a(o7Var, kc.c(), cancellationSignal));
    }
}
