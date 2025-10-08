package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.plugin.appbrand.service.h5;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a() {
        p1.f89028d.a();
        p1.f89029e.a();
        fl1.p.f231302b.a();
        p2.f89036b.a();
        w6.g(lh4.y.N.t(), true);
        p2.f89037c.a();
        w6.g(lh4.y.P.t(), true);
        p2.f89038d.a();
        w6.g(lh4.y.Q.t(), true);
        lh4.y yVarF = j3.f88961a.f();
        synchronized (yVarF.H) {
            HashMap map = yVarF.H;
            LinkedHashMap linkedHashMap = new LinkedHashMap(ph5.b1.c(map.size()));
            for (Object obj : map.entrySet()) {
                Map.Entry entry = (Map.Entry) obj;
                yVarF.J0(((Number) entry.getValue()).intValue()).destroy();
                linkedHashMap.put(oh5.f0.f319900a, ((Map.Entry) obj).getValue());
            }
            yVarF.H.clear();
        }
        w6.g(lh4.y.R.t(), true);
        rj1.f0.f346480g.a();
        rj1.f0.f346481h.a();
        rj1.f0.f346482i.a();
        kl1.f.f291318b.a();
        v1.g().d();
        ((y3) ((oh5.n) ih4.b.C).getValue()).a();
        d.f88845c.clear();
        d.f88843a.clear();
        ih4.z.f270130a.f().d();
        Iterator it = ((List) ((oh5.n) ih4.z.f270137h).getValue()).iterator();
        while (it.hasNext()) {
            ((h5) bv4.n0.c(h5.class)).E5((String) it.next(), 0);
        }
        ll1.c.f298678a.d().d();
        fl1.u.f231307a.a();
    }
}
