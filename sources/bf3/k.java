package bf3;

import android.os.Message;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;
import sn0.p;
import we3.n;

/* loaded from: classes7.dex */
public class k extends q3 {

    /* renamed from: a */
    public final /* synthetic */ l f15068a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, String str) {
        super(str);
        this.f15068a = lVar;
        setLogging(false);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        try {
            int i16 = message.what;
            if (i16 != 0) {
                if (i16 == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    kf3.a aVar = (kf3.a) message.obj;
                    try {
                        aVar.run();
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Priority.PriorityTaskRunner", e16, "MESSAGE_ONCE_RUN_TASK %s", aVar.a());
                    }
                    m2.j("MicroMsg.Priority.PriorityTaskRunner", "Once Run Task %s Use Time %d", aVar.a(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    return;
                }
                if (i16 != 2) {
                    m2.s("MicroMsg.Priority.PriorityTaskRunner", "msg.what = " + message.what, null);
                    return;
                } else {
                    k kVar = this.f15068a.f15070b;
                    if (kVar != null) {
                        kVar.removeMessages(2);
                    }
                    m2.j("MicroMsg.Priority.PriorityTaskRunner", "MESSAGE_PRE_DOWNLOAD_CHECK", null);
                    ((t0) t0.f344539d).g(new ff3.f(((n) n0.c(n.class)).Ia()));
                    return;
                }
            }
            m2.j("MicroMsg.Priority.PriorityTaskRunner", "priority runner tick", null);
            k kVar2 = this.f15068a.f15070b;
            if (kVar2 != null) {
                kVar2.removeMessages(0);
            }
            k kVar3 = this.f15068a.f15070b;
            if (kVar3 != null) {
                kVar3.sendEmptyMessageDelayed(0, 120000L);
            }
            if (!((n) n0.c(n.class)).f391488y.c() && ((n) n0.c(n.class)).f391488y.b()) {
                ((n) n0.c(n.class)).f391488y.d();
            }
            ((n) n0.c(n.class)).requireAccountInitialized();
            if (!(!x8.K0(r11.f391489z.f220876d))) {
                n nVar = (n) n0.c(n.class);
                nVar.requireAccountInitialized();
                if (nVar.f391489z.a()) {
                    n nVar2 = (n) n0.c(n.class);
                    nVar2.requireAccountInitialized();
                    nVar2.f391489z.c();
                }
            }
            if (kf3.c.c()) {
                this.f15068a.a(new kf3.c());
            }
            ((ck.f) ((p) n0.c(p.class))).aa(null, false);
            l lVar = this.f15068a;
            lVar.getClass();
            ((t0) t0.f344539d).g(new j(lVar));
        } catch (Exception e17) {
            m2.n("MicroMsg.Priority.PriorityTaskRunner", e17, "handle priority msg", new Object[0]);
        }
    }
}
