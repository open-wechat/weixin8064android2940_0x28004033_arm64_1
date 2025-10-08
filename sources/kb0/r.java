package kb0;

import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.events.CheckF2FCameraIsOpenEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.backgroundrunning.b1;
import com.tencent.mm.sdk.platformtools.a3;
import nd4.p0;
import rg0.j1;
import s00.x0;
import yc4.v;

@cv4.b
/* loaded from: classes13.dex */
public class r extends w implements lb0.n {
    public boolean aa() {
        boolean zA;
        boolean z16 = v.fa().f166578e;
        boolean zXd = ((v4) ((x0) n0.c(x0.class))).Xd();
        if (n0.h(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class)) {
            ((b1) ((com.tencent.mm.plugin.appbrand.backgroundrunning.x0) n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class))).getClass();
            com.tencent.mm.plugin.appbrand.av_device_usage.q qVar = com.tencent.mm.plugin.appbrand.av_device_usage.q.f72322d;
            zA = com.tencent.mm.plugin.appbrand.av_device_usage.o.f72305a.a(b41.d.f11851h).a();
        } else {
            zA = false;
        }
        if (!p0.d() && !gp.b.H()) {
            CheckF2FCameraIsOpenEvent checkF2FCameraIsOpenEvent = new CheckF2FCameraIsOpenEvent();
            checkF2FCameraIsOpenEvent.e();
            checkF2FCameraIsOpenEvent.f51395g.getClass();
            gp.b.r();
            if (!gp.b.o(a3.f181960a, false) && !zXd && !zA && !z16) {
                return false;
            }
        }
        return true;
    }

    public boolean da() {
        if (j1.a()) {
            return v.fa().f166578e || ((s95.m) n0.c(s95.m.class)).a1();
        }
        return false;
    }
}
