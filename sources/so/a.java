package so;

import android.os.SystemClock;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public static final a f357636d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.CsoStartup", "try preloading", null);
        if (z.f182635t) {
            oh5.g gVar = g.f357641a;
            oh5.g gVar2 = g.f357641a;
            if (o.b(((r4) ((n) gVar2).getValue()).s("preloaded"), g.f357642b)) {
                m2.j("MicroMsg.CsoStartup", "skip preload because token \"" + g.f357642b + "\" is not updated", null);
            } else {
                try {
                    ((r4) ((n) gVar2).getValue()).A("preloaded", g.f357642b);
                    long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                    zb.e eVar = zb.e.f443244d;
                    if (CsoLoader.f27465b) {
                        eVar.invoke();
                    } else {
                        synchronized (CsoLoader.f27466c) {
                            if (CsoLoader.f27465b) {
                                eVar.invoke();
                            } else {
                                CsoLoader.f27469f = eVar;
                            }
                        }
                    }
                    m2.j("MicroMsg.CsoStartup", "preload all cost " + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis) + " ms", null);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.CsoStartup", th6, "Preload all failed.", new Object[0]);
                }
            }
        } else {
            m2.j("MicroMsg.CsoStartup", "skip preload because cso is not enabled", null);
        }
        return f0.f319900a;
    }
}
