package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.f5;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public abstract class s0 {

    /* renamed from: a */
    public static final ConcurrentHashMap f66666a = new ConcurrentHashMap();

    public static t0 a(Object obj) {
        t0 t0Var = (t0) f66666a.get(obj);
        if (t0Var == null) {
            for (zq.q qVar : ((zq.c) zq.g.f(i1.class)).all()) {
                if (qVar.hasKey(obj)) {
                    t0Var = (t0) qVar.get();
                }
            }
        }
        if (t0Var == null) {
            String str = com.tencent.mm.app.z.f51272c;
            f5 f5Var = v55.q0.f378960a;
            if (obj != null) {
                try {
                    Set set = v55.q0.f378964e;
                    if (!((HashSet) set).contains(obj)) {
                        synchronized (set) {
                            if (!((HashSet) set).contains(obj)) {
                                ((HashSet) set).add(obj);
                                if (v55.q0.f378960a.b("reportMissingIMessageExtension")) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MissingMessageListenerReporter", String.format("%s;%s", "IMessageExtension", obj), null);
                                }
                            }
                        }
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MissingMessageListenerReporter", th6, "fail to call reportMissingIMessageExtension(%s,%s)", str, obj);
                }
            }
        }
        return t0Var;
    }
}
