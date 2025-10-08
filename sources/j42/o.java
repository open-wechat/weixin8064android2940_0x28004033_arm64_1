package j42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import urgen.ur_0025.UR_5379;
import wq4.rq0;

/* loaded from: classes9.dex */
public abstract class o {
    public static final void a(rq0 rq0Var) {
        kotlin.jvm.internal.o.g(rq0Var, "<this>");
        rq0Var.set(3, 0);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.W).getValue()).p()).intValue() == 1) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 1));
        }
        if (si2.a.f356514a.a()) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 2));
        }
        if (((Number) ((o32.g) ((oh5.n) a20.W1).getValue()).p()).intValue() == 1) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 4));
        }
        if (((Number) ((o32.g) ((oh5.n) a20.f118942a2).getValue()).p()).intValue() == 1) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 8));
        }
        rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 16 | 32 | 64 | 128 | 256));
        g12.g gVar = g12.g.f235098a;
        if (gVar.b()) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 512));
        }
        if (gVar.c()) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 1024));
        }
        rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 32768));
        rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 16384));
        if (((Number) a20Var.L().p()).intValue() == 1) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 1048576));
        }
        if (((Number) ((o32.g) ((oh5.n) a20.f119256v2).getValue()).p()).intValue() == 1) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | TPMediaCodecProfileLevel.HEVCHighTierLevel62));
        }
        if (oc0.f120146a.l() == 1) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 67108864));
        }
        rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | TPMediaCodecProfileLevel.HEVCMainTierLevel62));
        b94.c cVar = (b94.c) ((oh5.n) ((mp2.g) ((o00.e) bv4.n0.c(o00.e.class))).f306132e).getValue();
        if ((cVar != null ? UR_5379.UR_FC8F(((b94.e) cVar).getCppPointer()) : 0) > 0) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 268435456));
        }
        m2.j("FinderCgiExt", "[fillExptFlag] exptFlag=" + rq0Var.getInteger(3), null);
    }

    public static final boolean b(int i16, int i17) {
        return i17 == -4012 && i16 == 4;
    }
}
