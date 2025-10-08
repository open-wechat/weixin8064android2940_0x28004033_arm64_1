package im1;

import com.tencent.mm.autogen.events.GetCardCountEvent;
import com.tencent.mm.sdk.platformtools.m2;
import gm1.f0;
import rd5.t0;
import rg0.j1;
import um1.a0;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GetCardCountEvent f270920d;

    public b(c cVar, GetCardCountEvent getCardCountEvent) {
        this.f270920d = getCardCountEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (j1.a()) {
            boolean z16 = this.f270920d.f51727g.f213151a;
            m2.j("MicroMsg.SubCoreCard.cardGetCountListener", "GetCardCountEvent isForceGet is " + z16, null);
            boolean zT = a0.t();
            boolean zA = a0.A();
            if (zT && zA) {
                m2.j("MicroMsg.SubCoreCard.cardGetCountListener", "card entrance and share card entrance is open", null);
                return;
            }
            if (z16) {
                j1.n().f345592b.g(new f0());
            } else {
                Integer num = (Integer) j1.u().d().l(282882, null);
                if (((int) (System.currentTimeMillis() / 1000)) - (num != null ? num.intValue() : 0) >= 7200) {
                    j1.n().f345592b.g(new f0());
                }
            }
            ((t0) t0.f344539d).h(new a(this, zA, zT), "SubCoreCard-doSyncNetScene");
        }
    }
}
