package f74;

import gf5.uu;
import gf5.vu;
import gf5.wu;
import java.util.Map;

/* loaded from: classes9.dex */
public final class g3 extends i3 {

    /* renamed from: e */
    public final bd0.p1 f226697e;

    public g3(bd0.p1 p1Var, wu wuVar) {
        this.f226697e = p1Var;
    }

    @Override // f74.i3
    public void g0(u01.g0 g0Var, Map map, di5.l lVar) {
        kotlin.jvm.internal.o.d(g0Var);
        uu uuVarB0 = g0Var.B0();
        if (this.f226697e == null) {
            StringBuilder sb6 = new StringBuilder("no engine found, handlerId: ");
            sb6.append(uuVarB0.f245128h[1] ? uuVarB0.f245124d : "");
            String string = sb6.toString();
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PlatformHybridRouter", string, null);
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new f3(this, uuVarB0, map, null), 3, null);
        }
        vu vuVar = new vu();
        vuVar.f245610d = uuVarB0.f245128h[1] ? uuVarB0.f245124d : "";
        vuVar.f245611e[1] = true;
        if (lVar != null) {
            lVar.invoke(vuVar);
        }
    }

    @Override // u01.e0
    public String i() {
        return "java";
    }
}
