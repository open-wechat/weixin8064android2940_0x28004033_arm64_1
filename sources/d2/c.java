package d2;

import a2.g;
import a2.n0;
import a2.u;
import a2.z;
import c2.d;
import c2.i;
import i3.s;
import kotlin.jvm.internal.o;
import z1.e;
import z1.h;
import z1.k;
import z1.l;

/* loaded from: classes12.dex */
public abstract class c {

    /* renamed from: d, reason: collision with root package name */
    public n0 f207571d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f207572e;

    /* renamed from: f, reason: collision with root package name */
    public z f207573f;

    /* renamed from: g, reason: collision with root package name */
    public float f207574g = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public s f207575h = s.Ltr;

    public abstract boolean b(float f16);

    public abstract boolean e(z zVar);

    public boolean f(s layoutDirection) {
        o.g(layoutDirection, "layoutDirection");
        return false;
    }

    public final void g(i draw, long j16, float f16, z zVar) {
        o.g(draw, "$this$draw");
        if (!(this.f207574g == f16)) {
            if (!b(f16)) {
                if (f16 == 1.0f) {
                    n0 n0Var = this.f207571d;
                    if (n0Var != null) {
                        ((g) n0Var).c(f16);
                    }
                    this.f207572e = false;
                } else {
                    n0 gVar = this.f207571d;
                    if (gVar == null) {
                        gVar = new g();
                        this.f207571d = gVar;
                    }
                    ((g) gVar).c(f16);
                    this.f207572e = true;
                }
            }
            this.f207574g = f16;
        }
        if (!o.b(this.f207573f, zVar)) {
            if (!e(zVar)) {
                if (zVar == null) {
                    n0 n0Var2 = this.f207571d;
                    if (n0Var2 != null) {
                        ((g) n0Var2).f(null);
                    }
                    this.f207572e = false;
                } else {
                    n0 gVar2 = this.f207571d;
                    if (gVar2 == null) {
                        gVar2 = new g();
                        this.f207571d = gVar2;
                    }
                    ((g) gVar2).f(zVar);
                    this.f207572e = true;
                }
            }
            this.f207573f = zVar;
        }
        s layoutDirection = draw.getLayoutDirection();
        if (this.f207575h != layoutDirection) {
            f(layoutDirection);
            this.f207575h = layoutDirection;
        }
        float fD = k.d(draw.a()) - k.d(j16);
        float fB = k.b(draw.a()) - k.b(j16);
        ((d) ((c2.b) draw.u()).f19071a).b(0.0f, 0.0f, fD, fB);
        if (f16 > 0.0f && k.d(j16) > 0.0f && k.b(j16) > 0.0f) {
            if (this.f207572e) {
                z1.g gVarA = h.a(e.f441007b, l.a(k.d(j16), k.b(j16)));
                u uVarA = ((c2.b) draw.u()).a();
                n0 gVar3 = this.f207571d;
                if (gVar3 == null) {
                    gVar3 = new g();
                    this.f207571d = gVar3;
                }
                try {
                    uVarA.k(gVarA, gVar3);
                    i(draw);
                } finally {
                    uVarA.b();
                }
            } else {
                i(draw);
            }
        }
        ((d) ((c2.b) draw.u()).f19071a).b(-0.0f, -0.0f, -fD, -fB);
    }

    public abstract long h();

    public abstract void i(i iVar);
}
