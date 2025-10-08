package ib1;

import com.tencent.mm.plugin.appbrand.jsapi.audio.c2;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class w0 implements r0 {

    /* renamed from: d */
    public final Collection f269149d;

    /* renamed from: e */
    public final Collection f269150e;

    static {
        new w0();
    }

    public w0() {
        HashSet hashSet = new HashSet();
        this.f269149d = hashSet;
        HashSet hashSet2 = new HashSet();
        this.f269150e = hashSet2;
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.sensor.c.class);
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.sensor.i.class);
        hashSet.add(u51.p.class);
        hashSet2.add(r41.m.class);
        hashSet2.add(j61.d.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.c0.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.g0.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.x.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.y.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.c0.class);
        hashSet2.add(c2.class);
        hashSet2.add(com.tencent.mm.plugin.appbrand.jsapi.audio.k0.class);
    }

    @Override // ib1.r0
    public boolean h4(com.tencent.mm.plugin.appbrand.jsapi.h hVar) {
        if (hVar == null) {
            return false;
        }
        return s2(hVar.getClass());
    }

    @Override // ib1.r0
    public boolean s2(Class cls) {
        if (cls == null) {
            return false;
        }
        return ((HashSet) this.f269150e).contains(cls) || ((HashSet) this.f269149d).contains(cls);
    }
}
