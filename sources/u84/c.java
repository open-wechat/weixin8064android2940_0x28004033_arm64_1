package u84;

import b94.e2;
import b94.k2;
import b94.m1;
import b94.x0;
import b94.y0;
import bv4.n0;
import com.tencent.unit_rc.BaseObject;
import kotlin.jvm.internal.o;
import o74.r;
import pa0.z2;
import vj.q8;
import z74.b0;
import z74.s;

/* loaded from: classes9.dex */
public final class c extends BaseObject implements m1 {

    /* renamed from: d, reason: collision with root package name */
    public final g84.c f371545d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f371546e;

    public c(g84.c playAppConfig) {
        o.g(playAppConfig, "playAppConfig");
        this.f371545d = playAppConfig;
    }

    @Override // b94.m1
    public e2 F() {
        x0 x0VarU1;
        if (this.f371546e == null) {
            boolean zBa = ((z2) ((q8) n0.c(q8.class))).Ba();
            g84.c cVar = this.f371545d;
            if (zBa) {
                b0 b0VarA = z74.b.f442414b.a(cVar.m(), cVar.p());
                this.f371546e = b0VarA;
                s sVarR0 = r.f317237d.r0();
                sVarR0.getClass();
                b0VarA.w0(sVarR0.f442544h);
                e2 e2VarJ0 = b0VarA.j0();
                if (e2VarJ0 != null) {
                    ((k2) e2VarJ0).s1(sVarR0.f442546j);
                }
                e2 e2VarJ02 = b0VarA.j0();
                if (e2VarJ02 != null && (x0VarU1 = ((k2) e2VarJ02).u1()) != null) {
                    ((y0) x0VarU1).g0(sVarR0.f442545i);
                }
                sVarR0.f442539c = b0VarA;
                sVarR0.c();
            } else {
                this.f371546e = r.f317237d.G0().j0(true, cVar.m(), cVar.p());
            }
        }
        b0 b0Var = this.f371546e;
        if (b0Var != null) {
            return b0Var.j0();
        }
        return null;
    }
}
