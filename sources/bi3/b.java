package bi3;

import com.tencent.mm.plugin.recordvideo.background.provider.WeSeeProvider;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg0.j1;
import xu4.a0;

/* loaded from: classes4.dex */
public final class b {
    public b(i iVar) {
    }

    public final void a() {
        b bVar = WeSeeProvider.f146435g;
        m2.j("MicroMsg.WeSeeProvider", "delete fun", null);
        a0 a0Var = j1.u().f345459f;
        o.f(a0Var, "getDataDB(...)");
        a aVar = new a(a0Var);
        int count = aVar.getCount();
        if (count == 0) {
            return;
        }
        if (count > 1) {
            m2.e("MicroMsg.WeSeeProvider", "delete count error, count: " + count + ' ', null);
        }
        aVar.delete(WeSeeProvider.f146441p);
    }

    public final void b(String weSeeUri, long j16) {
        o.g(weSeeUri, "weSeeUri");
        b bVar = WeSeeProvider.f146435g;
        m2.j("MicroMsg.WeSeeProvider", "insert fun", null);
        a0 a0Var = j1.u().f345459f;
        o.f(a0Var, "getDataDB(...)");
        a aVar = new a(a0Var);
        c cVar = new c();
        cVar.field_weSeeUri = weSeeUri;
        cVar.field_time = j16;
        if (aVar.getCount() == 0) {
            m2.j("MicroMsg.WeSeeProvider", "insert weseeProvider:" + weSeeUri + ", time:" + j16, null);
            aVar.insert(cVar);
            return;
        }
        m2.j("MicroMsg.WeSeeProvider", "update weseeProvider:" + weSeeUri + ", time:" + j16, null);
        aVar.update((long) WeSeeProvider.f146441p, cVar);
    }
}
