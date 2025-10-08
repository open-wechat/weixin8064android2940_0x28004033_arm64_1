package i1;

import j1.d4;
import j1.d5;
import j1.p4;
import java.util.Iterator;
import java.util.Map;
import kotlinx.coroutines.x0;
import q2.o0;
import t1.l0;

/* loaded from: classes12.dex */
public final class d extends w implements d4 {

    /* renamed from: e */
    public final boolean f266099e;

    /* renamed from: f */
    public final float f266100f;

    /* renamed from: g */
    public final d5 f266101g;

    /* renamed from: h */
    public final d5 f266102h;

    /* renamed from: i */
    public final l0 f266103i;

    public d(boolean z16, float f16, d5 d5Var, d5 d5Var2, kotlin.jvm.internal.i iVar) {
        super(z16, d5Var2);
        this.f266099e = z16;
        this.f266100f = f16;
        this.f266101g = d5Var;
        this.f266102h = d5Var2;
        this.f266103i = new l0();
    }

    @Override // j1.d4
    public void a() {
    }

    @Override // w0.s1
    public void b(c2.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        long j16 = ((a2.y) this.f266101g.getValue()).f779a;
        ((o0) fVar).b();
        f(fVar, this.f266100f, j16);
        Iterator it = ((t1.a0) this.f266103i.entrySet()).iterator();
        while (it.hasNext()) {
            r rVar = (r) ((Map.Entry) it.next()).getValue();
            float f16 = ((j) this.f266102h.getValue()).f266127d;
            if (!(f16 == 0.0f)) {
                long jB = a2.y.b(j16, f16, 0.0f, 0.0f, 0.0f, 14, null);
                rVar.getClass();
                if (rVar.f266147d == null) {
                    long jA = fVar.a();
                    float f17 = s.f266156a;
                    rVar.f266147d = Float.valueOf(Math.max(z1.k.d(jA), z1.k.b(jA)) * 0.3f);
                }
                Float f18 = rVar.f266148e;
                boolean z16 = rVar.f266146c;
                if (f18 == null) {
                    float f19 = rVar.f266145b;
                    rVar.f266148e = Float.isNaN(f19) ? Float.valueOf(s.a(fVar, z16, fVar.a())) : Float.valueOf(fVar.Q(f19));
                }
                if (rVar.f266144a == null) {
                    rVar.f266144a = new z1.e(fVar.z());
                }
                if (rVar.f266149f == null) {
                    rVar.f266149f = new z1.e(z1.f.a(z1.k.d(fVar.a()) / 2.0f, z1.k.b(fVar.a()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) ((p4) rVar.f266155l).getValue()).booleanValue() || ((Boolean) ((p4) rVar.f266154k).getValue()).booleanValue()) ? ((Number) rVar.f266150g.c()).floatValue() : 1.0f;
                Float f26 = rVar.f266147d;
                kotlin.jvm.internal.o.d(f26);
                float fFloatValue2 = f26.floatValue();
                Float f27 = rVar.f266148e;
                kotlin.jvm.internal.o.d(f27);
                float fA = j3.a.a(fFloatValue2, f27.floatValue(), ((Number) rVar.f266151h.c()).floatValue());
                z1.e eVar = rVar.f266144a;
                kotlin.jvm.internal.o.d(eVar);
                float fC = z1.e.c(eVar.f441011a);
                z1.e eVar2 = rVar.f266149f;
                kotlin.jvm.internal.o.d(eVar2);
                float fC2 = z1.e.c(eVar2.f441011a);
                v0.d dVar = rVar.f266152i;
                float fA2 = j3.a.a(fC, fC2, ((Number) dVar.c()).floatValue());
                z1.e eVar3 = rVar.f266144a;
                kotlin.jvm.internal.o.d(eVar3);
                float fD = z1.e.d(eVar3.f441011a);
                z1.e eVar4 = rVar.f266149f;
                kotlin.jvm.internal.o.d(eVar4);
                long jA2 = z1.f.a(fA2, j3.a.a(fD, z1.e.d(eVar4.f441011a), ((Number) dVar.c()).floatValue()));
                long jB2 = a2.y.b(jB, a2.y.d(jB) * fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
                if (z16) {
                    float fD2 = z1.k.d(fVar.a());
                    float fB = z1.k.b(fVar.a());
                    c2.b bVar = (c2.b) fVar.u();
                    long jB3 = bVar.b();
                    bVar.a().c();
                    ((c2.d) bVar.f19071a).a(0.0f, 0.0f, fD2, fB, 1);
                    c2.h.b(fVar, jB2, fA, jA2, 0.0f, null, null, 0, 120, null);
                    bVar.a().b();
                    bVar.c(jB3);
                } else {
                    c2.h.b(fVar, jB2, fA, jA2, 0.0f, null, null, 0, 120, null);
                }
            }
        }
    }

    @Override // j1.d4
    public void c() {
        this.f266103i.clear();
    }

    @Override // j1.d4
    public void d() {
        this.f266103i.clear();
    }

    @Override // i1.w
    public void e(y0.r interaction, x0 scope) throws Throwable {
        kotlin.jvm.internal.o.g(interaction, "interaction");
        kotlin.jvm.internal.o.g(scope, "scope");
        l0 l0Var = this.f266103i;
        Iterator it = ((t1.a0) l0Var.f360155e).iterator();
        while (it.hasNext()) {
            r rVar = (r) ((Map.Entry) it.next()).getValue();
            ((p4) rVar.f266155l).setValue(Boolean.TRUE);
            ((kotlinx.coroutines.a0) rVar.f266153j).T(oh5.f0.f319900a);
        }
        boolean z16 = this.f266099e;
        r rVar2 = new r(z16 ? new z1.e(interaction.f428562a) : null, this.f266100f, z16, null);
        l0Var.put(interaction, rVar2);
        kotlinx.coroutines.l.d(scope, null, null, new c(rVar2, this, interaction, null), 3, null);
    }

    @Override // i1.w
    public void g(y0.r interaction) throws Throwable {
        kotlin.jvm.internal.o.g(interaction, "interaction");
        r rVar = (r) this.f266103i.get(interaction);
        if (rVar != null) {
            ((p4) rVar.f266155l).setValue(Boolean.TRUE);
            ((kotlinx.coroutines.a0) rVar.f266153j).T(oh5.f0.f319900a);
        }
    }
}
