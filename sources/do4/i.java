package do4;

import bv4.n0;
import com.tencent.mm.plugin.zero.y0;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.f2;
import rg0.j1;
import sg0.x;

/* loaded from: classes10.dex */
public class i extends x {

    /* renamed from: d */
    public final /* synthetic */ String f215187d;

    public i(j jVar, String str) {
        this.f215187d = str;
    }

    @Override // sg0.t
    public void b() {
        if (j1.a()) {
            f2 f2VarDa = ((y0) ((eo4.f) n0.c(eo4.f.class))).da();
            String str = this.f215187d;
            f2VarDa.getClass();
            m2.j("MicroMsg.SyncService", "SyncService onAppForeground %s", str);
            if (j1.a() && j1.b().f345558p && !rg0.m.s()) {
                f2VarDa.h(3);
            }
        }
    }
}
