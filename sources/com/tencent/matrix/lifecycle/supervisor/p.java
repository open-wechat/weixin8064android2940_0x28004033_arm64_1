package com.tencent.matrix.lifecycle.supervisor;

import android.os.DeadObjectException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class p {

    /* renamed from: a */
    public final oh5.g f34275a = oh5.h.b(oh5.i.f319903d, o.f34274d);

    public final void a(ProcessToken supervisorToken, String str, String str2, boolean z16) {
        kotlin.jvm.internal.o.g(supervisorToken, "supervisorToken");
        ConcurrentHashMap concurrentHashMapC = c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMapC.entrySet()) {
            if (!kotlin.jvm.internal.o.b((ProcessToken) entry.getKey(), supervisorToken)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        b(linkedHashMap, new m(str, str2, z16));
    }

    public final void b(Map map, di5.l lVar) {
        for (Map.Entry entry : map.entrySet()) {
            try {
                lVar.invoke(entry);
            } catch (Throwable th6) {
                v vVar = v.f34296f;
                vi.j.d(v.a(vVar), th6, ((ProcessToken) entry.getKey()).f34205e + ((ProcessToken) entry.getKey()).f34206f, new Object[0]);
                if (th6 instanceof DeadObjectException) {
                    c().remove(entry.getKey());
                    vi.j.b(v.a(vVar), "remote process of proxy is dead, remove proxy: " + ((ProcessToken) entry.getKey()) + ". size[" + c().size() + ']', new Object[0]);
                }
            }
        }
    }

    public final ConcurrentHashMap c() {
        return (ConcurrentHashMap) this.f34275a.getValue();
    }
}
