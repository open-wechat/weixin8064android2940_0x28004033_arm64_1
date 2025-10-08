package p30;

import bv4.n0;
import com.tencent.mm.storage.i8;
import d30.o0;
import k30.e;
import k30.h;
import kotlin.jvm.internal.o;
import l73.q;
import lw.f0;
import lw.k0;
import lw.m0;
import sn0.g0;
import wn4.g;

/* loaded from: classes7.dex */
public final class c implements k30.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f323978d;

    public c(d dVar) {
        this.f323978d = dVar;
    }

    @Override // k30.b
    public void W(k30.c event) {
        e eVar;
        String str;
        h hVar;
        g gVarK;
        o.g(event, "event");
        k30.d dVar = k30.d.f285939f;
        k30.d dVar2 = event.f285929b;
        if (dVar2 == dVar) {
            this.f323978d.getClass();
            if (dVar2 != dVar || !event.f285933f || (eVar = event.f285934g) == null || (str = eVar.f285942b) == null || (hVar = event.f285936i) == null) {
                return;
            }
            o0 o0Var = hVar.f285963b.f285957e;
            f0 f0Var = (f0) n0.c(f0.class);
            wn4.b bVar = o0Var.f207697s;
            long j16 = event.f285930c;
            ((q) f0Var).getClass();
            if (str.length() == 0) {
                return;
            }
            Long lValueOf = (bVar == null || (gVarK = bVar.k()) == null) ? null : Long.valueOf(gVarK.o());
            if (lValueOf != null) {
                lValueOf.longValue();
                sn0.f0 f0Var2 = g0.U0;
                i8 i8VarK = f0Var2.k(str, j16);
                i8 i8VarL = f0Var2.l(str, lValueOf.longValue());
                if (i8VarL == null || i8VarK == null) {
                    return;
                }
                f0 f0Var3 = (f0) n0.c(f0.class);
                k0 k0Var = k0.f301130f;
                m0 m0Var = m0.f301148f;
                g gVarK2 = bVar.k();
                ((q) f0Var3).aa(k0Var, m0Var, i8VarL, gVarK2 != null ? gVarK2.k() : null, zu4.o.d(i8VarK), zu4.o.a(i8VarK), i8VarK.P0(), str);
            }
        }
    }
}
