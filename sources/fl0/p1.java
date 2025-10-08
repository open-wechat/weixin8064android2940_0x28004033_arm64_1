package fl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public final class p1 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public k0 f231139b;

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        k0 k0Var = new k0();
        u0 u0VarG = u1.f231191a.g();
        if (u0VarG.f231188a) {
            u0VarG.c().lock(new i0(k0Var, u0VarG));
        }
        this.f231139b = k0Var;
        u1 u1Var = u1.f231191a;
        synchronized (u1Var.c()) {
            u1Var.c().clear();
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        Throwable th6;
        k0 k0Var = this.f231139b;
        if (k0Var != null) {
            k0 k0Var2 = new k0();
            u1 u1Var = u1.f231191a;
            u0 u0VarG = u1Var.g();
            if (u0VarG.f231188a) {
                u0VarG.c().lock(new i0(k0Var2, u0VarG));
            }
            j0 j0Var = new j0(k0Var, k0Var2);
            long j16 = j0Var.f436477d;
            if (j16 > 600000 && (!((k0) j0Var.f436476c).b().isEmpty())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ((com.tencent.mm.feature.performance.q) ((c70.r2) bv4.n0.c(c70.r2.class))).sa(j16, j0Var, linkedHashMap, new o1(j0Var, linkedHashMap, j16));
                long jC = fi5.d.c((((k0) j0Var.f436476c).f231221g.f436542a.floatValue() * 100.0f) / j16);
                long j17 = j16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
                synchronized (u1Var.c()) {
                    th6 = (Throwable) u1Var.c().get(((r) ph5.n0.V(((k0) j0Var.f436476c).b())).f231156d);
                }
                zn.a.a(1, "statsBinderProxy", th6, linkedHashMap, String.valueOf(j17), ((r) ((k0) j0Var.f436476c).b().get(0)).f231156d, String.valueOf(((k0) j0Var.f436476c).f231220f.f436542a.longValue() / j17), String.valueOf(jC));
            }
        }
        u1 u1Var2 = u1.f231191a;
        synchronized (u1Var2.c()) {
            u1Var2.c().clear();
        }
        this.f231139b = null;
    }
}
