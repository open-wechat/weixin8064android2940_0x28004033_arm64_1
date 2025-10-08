package r75;

import com.tencent.mm.repairer.config.x2c.RepairerConfigX2COpenFlag;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class p0 {
    public p0(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(p0 p0Var) {
        p0Var.getClass();
        int iG = v55.c1.f378898a.g(new RepairerConfigX2COpenFlag());
        m2.j("MicroMsg.X2C", "updateX2COpenFlag exptFlag:true repairerFlag:" + iG, null);
        if (iG == 0) {
            m2.j("MicroMsg.X2C", "openX2C", null);
            q0.f343068f = true;
            di5.a aVar = q0.f343070h;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        if (iG != 1) {
            if (iG != 2) {
                return;
            }
            m2.j("MicroMsg.X2C", "closeX2C", null);
            q0.f343068f = false;
            return;
        }
        m2.j("MicroMsg.X2C", "openX2C", null);
        q0.f343068f = true;
        di5.a aVar2 = q0.f343070h;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    public final f0 b() {
        f0 f0Var = q0.f343065c;
        return f0Var == null ? q0.f343067e : f0Var;
    }
}
