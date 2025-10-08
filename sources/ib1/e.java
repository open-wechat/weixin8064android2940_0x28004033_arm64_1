package ib1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Set f269090a = new HashSet();

    static {
        f269090a.add(o51.z0.NAME);
        f269090a.add(o51.c1.NAME);
        f269090a.add("operateXWebLivePlayer");
        f269090a.add(q81.e.NAME);
        f269090a.add(com.tencent.mm.plugin.appbrand.jsapi.audio.k1.NAME);
        Collections.addAll(f269090a, p41.k0.NAME, j81.g.NAME, p41.p0.NAME);
        Collections.addAll(f269090a, i61.s.NAME, i61.c.NAME, i61.d1.NAME, i61.e1.NAME, i61.c1.NAME, i61.c0.NAME, i61.f.NAME, i61.x.NAME, i61.v.NAME);
        Collections.addAll(f269090a, com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, com.tencent.mm.plugin.appbrand.jsapi.lbs.l.NAME, com.tencent.mm.plugin.appbrand.jsapi.lbs.q.NAME, com.tencent.mm.plugin.appbrand.jsapi.lbs.w.NAME);
        f269090a.add(j61.r.NAME);
        f269090a.add(q51.n1.NAME);
    }

    public static void a(String str) {
        ((HashSet) f269090a).add(str);
    }
}
