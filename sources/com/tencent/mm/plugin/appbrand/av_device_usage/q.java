package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes8.dex */
public final class q implements b41.g {

    /* renamed from: d */
    public static final q f72322d = new q();

    /* renamed from: e */
    public static final oh5.g f72323e = oh5.h.a(p.f72319d);

    @Override // b41.g
    public boolean F() {
        return true;
    }

    @Override // b41.g
    public b41.c R3(b41.d scene, b41.h hVar) {
        kotlin.jvm.internal.o.g(scene, "scene");
        v vVar = (v) ((Map) ((oh5.n) f72323e).getValue()).get(scene);
        return vVar != null ? vVar.R3(scene, hVar) : b41.b.f11846a;
    }

    @Override // b41.g
    public void T(b41.d scene, boolean z16, String token) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(token, "token");
        o oVar = o.f72305a;
        m2.j("MicroMsg.AVDeviceUsageDatas", "markInUse, scene: " + scene.name() + ", inUse: " + z16 + ", token: " + token, null);
        synchronized (oVar) {
            if (!z16) {
                HashSet hashSet = (HashSet) o.f72314j.get(scene);
                if (hashSet != null) {
                    hashSet.remove(token);
                }
            } else {
                HashMap map = o.f72314j;
                Object hashSet2 = map.get(scene);
                if (hashSet2 == null) {
                    hashSet2 = new HashSet();
                    map.put(scene, hashSet2);
                }
                ((HashSet) hashSet2).add(token);
            }
        }
    }
}
