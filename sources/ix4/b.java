package ix4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import rg0.j1;

/* loaded from: classes6.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final int a() {
        eo4.e eVar;
        r4 r4VarH = r4.H("startup_cost_info");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        int iN = r4VarH.n("device_benchmark_level", Integer.MIN_VALUE);
        if (iN != Integer.MIN_VALUE) {
            return iN;
        }
        int i16 = 0;
        if (!a3.q()) {
            return 0;
        }
        try {
            eVar = (eo4.e) j1.s(eo4.e.class);
        } catch (Throwable th6) {
            m2.n("ChattingFpsCollector", th6, "[tomys] Cannot get config value, return 0 as benchmark level.", new Object[0]);
        }
        if (eVar == null) {
            m2.e("ChattingFpsCollector", "[tomys] Cannot get config service on main process, return 0 as benchmark level.", null);
            return 0;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) eVar).b().b("ClientBenchmarkLevel", Integer.MIN_VALUE);
        if (iB >= 0) {
            r4VarH.x("device_benchmark_level", iB);
            i16 = iB;
        } else {
            m2.e("ChattingFpsCollector", "[tomys] Cannot get config value, return 0 as benchmark level.", null);
        }
        return i16;
    }
}
