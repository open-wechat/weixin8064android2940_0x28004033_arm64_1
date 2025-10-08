package rm3;

import bv4.n0;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes9.dex */
public final class h extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public long f347118d;

    public h() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ActivateEvent event = (ActivateEvent) iEvent;
        o.g(event, "event");
        if (!event.f51310g.f212526a) {
            if (j1.a()) {
                if (this.f347118d == 0) {
                    Object objM = j1.u().d().m(y2.USERINOF_WATCH_SO_RES_CHECK_LAST_TIME_LONG_SYNC, 0L);
                    o.e(objM, "null cannot be cast to non-null type kotlin.Long");
                    this.f347118d = ((Long) objM).longValue();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f347118d >= 86400000) {
                    if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_rtos_auto_dowanload_so_enable_android, 0) == 1) {
                        m2.j("MicroMsg.Rtos.SoResCheckListener", "rtos auto check so resource", null);
                        this.f347118d = jCurrentTimeMillis;
                        j1.u().d().x(y2.USERINOF_WATCH_SO_RES_CHECK_LAST_TIME_LONG_SYNC, Long.valueOf(jCurrentTimeMillis));
                        n nVar = ((sm3.l) ((mm3.e) n0.c(mm3.e.class))).f357514o;
                        nVar.getClass();
                        m2.j("MicroMsg.Rtos.SoResMgr", "autoCheckSoRes", null);
                        nVar.f347139a.g(null);
                    } else {
                        m2.j("MicroMsg.Rtos.SoResCheckListener", "rtos disable auto check so resource", null);
                    }
                }
            } else {
                m2.s("MicroMsg.Rtos.SoResCheckListener", "acc no ready.", null);
            }
        }
        return false;
    }
}
