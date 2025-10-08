package c2;

import a2.u;

/* loaded from: classes12.dex */
public final class d implements k {

    /* renamed from: a */
    public final /* synthetic */ g f19077a;

    public d(g gVar) {
        this.f19077a = gVar;
    }

    public void a(float f16, float f17, float f18, float f19, int i16) {
        ((b) this.f19077a).a().f(f16, f17, f18, f19, i16);
    }

    public void b(float f16, float f17, float f18, float f19) {
        g gVar = this.f19077a;
        b bVar = (b) gVar;
        u uVarA = bVar.a();
        long jA = z1.l.a(z1.k.d(((b) gVar).b()) - (f18 + f16), z1.k.b(((b) gVar).b()) - (f19 + f17));
        if (!(z1.k.d(jA) >= 0.0f && z1.k.b(jA) >= 0.0f)) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero".toString());
        }
        bVar.c(jA);
        uVarA.g(f16, f17);
    }

    public void c(float f16, float f17, long j16) {
        u uVarA = ((b) this.f19077a).a();
        uVarA.g(z1.e.c(j16), z1.e.d(j16));
        uVarA.q(f16, f17);
        uVarA.g(-z1.e.c(j16), -z1.e.d(j16));
    }

    public void d(float f16, float f17) {
        ((b) this.f19077a).a().g(f16, f17);
    }
}
