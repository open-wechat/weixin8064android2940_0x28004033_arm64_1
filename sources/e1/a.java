package e1;

import a2.a1;
import a2.k0;
import a2.l0;
import a2.m0;
import i3.s;
import kotlin.jvm.internal.o;
import z1.g;
import z1.h;
import z1.i;
import z1.k;

/* loaded from: classes12.dex */
public abstract class a implements a1 {

    /* renamed from: a */
    public final b f217663a;

    /* renamed from: b */
    public final b f217664b;

    /* renamed from: c */
    public final b f217665c;

    /* renamed from: d */
    public final b f217666d;

    public a(b topStart, b topEnd, b bottomEnd, b bottomStart) {
        o.g(topStart, "topStart");
        o.g(topEnd, "topEnd");
        o.g(bottomEnd, "bottomEnd");
        o.g(bottomStart, "bottomStart");
        this.f217663a = topStart;
        this.f217664b = topEnd;
        this.f217665c = bottomEnd;
        this.f217666d = bottomStart;
    }

    @Override // a2.a1
    public final m0 a(long j16, s layoutDirection, i3.f density) {
        o.g(layoutDirection, "layoutDirection");
        o.g(density, "density");
        float fA = this.f217663a.a(j16, density);
        float fA2 = this.f217664b.a(j16, density);
        float fA3 = this.f217665c.a(j16, density);
        float fA4 = this.f217666d.a(j16, density);
        float fC = k.c(j16);
        float f16 = fA + fA4;
        if (f16 > fC) {
            float f17 = fC / f16;
            fA *= f17;
            fA4 *= f17;
        }
        float f18 = fA2 + fA3;
        if (f18 > fC) {
            float f19 = fC / f18;
            fA2 *= f19;
            fA3 *= f19;
        }
        if (!(fA >= 0.0f && fA2 >= 0.0f && fA3 >= 0.0f && fA4 >= 0.0f)) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (((fA + fA2) + fA3) + fA4 == 0.0f) {
            return new k0(h.a(z1.e.f441007b, j16));
        }
        g gVarA = h.a(z1.e.f441007b, j16);
        s sVar = s.Ltr;
        long jB = z1.b.b(layoutDirection == sVar ? fA : fA2, 0.0f, 2, null);
        if (layoutDirection == sVar) {
            fA = fA2;
        }
        long jB2 = z1.b.b(fA, 0.0f, 2, null);
        long jB3 = z1.b.b(layoutDirection == sVar ? fA3 : fA4, 0.0f, 2, null);
        if (layoutDirection != sVar) {
            fA4 = fA3;
        }
        return new l0(new i(gVarA.f441013a, gVarA.f441014b, gVarA.f441015c, gVarA.f441016d, jB, jB2, jB3, z1.b.b(fA4, 0.0f, 2, null), null));
    }
}
