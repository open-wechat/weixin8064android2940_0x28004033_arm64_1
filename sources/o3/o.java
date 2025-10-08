package o3;

/* loaded from: classes15.dex */
public class o extends q {

    /* renamed from: c */
    public final g f316215c;

    /* renamed from: d */
    public o f316216d;

    /* renamed from: e */
    public float f316217e;

    /* renamed from: f */
    public o f316218f;

    /* renamed from: g */
    public float f316219g;

    /* renamed from: i */
    public o f316221i;

    /* renamed from: h */
    public int f316220h = 0;

    /* renamed from: j */
    public p f316222j = null;

    /* renamed from: k */
    public int f316223k = 1;

    /* renamed from: l */
    public p f316224l = null;

    public o(g gVar) {
        this.f316215c = gVar;
    }

    @Override // o3.q
    public void e() {
        int i16;
        o oVar;
        o oVar2;
        o oVar3;
        o oVar4;
        o oVar5;
        o oVar6;
        float fL;
        float f16;
        o oVar7;
        boolean z16 = true;
        if (this.f316227b == 1 || (i16 = this.f316220h) == 4) {
            return;
        }
        p pVar = this.f316222j;
        if (pVar != null) {
            if (pVar.f316227b != 1) {
                return;
            } else {
                this.f316217e = this.f316223k * pVar.f316225c;
            }
        }
        p pVar2 = this.f316224l;
        if (pVar2 != null) {
            if (pVar2.f316227b != 1) {
                return;
            } else {
                float f17 = pVar2.f316225c;
            }
        }
        if (i16 == 1 && ((oVar7 = this.f316216d) == null || oVar7.f316227b == 1)) {
            if (oVar7 == null) {
                this.f316218f = this;
                this.f316219g = this.f316217e;
            } else {
                this.f316218f = oVar7.f316218f;
                this.f316219g = oVar7.f316219g + this.f316217e;
            }
            b();
            return;
        }
        g gVar = this.f316215c;
        if (i16 != 2 || (oVar4 = this.f316216d) == null || oVar4.f316227b != 1 || (oVar5 = this.f316221i) == null || (oVar6 = oVar5.f316216d) == null || oVar6.f316227b != 1) {
            if (i16 != 3 || (oVar = this.f316216d) == null || oVar.f316227b != 1 || (oVar2 = this.f316221i) == null || (oVar3 = oVar2.f316216d) == null || oVar3.f316227b != 1) {
                if (i16 == 5) {
                    gVar.f316133b.s();
                    return;
                }
                return;
            } else {
                this.f316218f = oVar.f316218f;
                oVar2.f316218f = oVar3.f316218f;
                this.f316219g = oVar.f316219g + this.f316217e;
                oVar2.f316219g = oVar3.f316219g + oVar2.f316217e;
                b();
                this.f316221i.b();
                return;
            }
        }
        this.f316218f = oVar4.f316218f;
        oVar5.f316218f = oVar6.f316218f;
        f fVar = gVar.f316134c;
        f fVar2 = f.RIGHT;
        int i17 = 0;
        if (fVar != fVar2 && fVar != f.BOTTOM) {
            z16 = false;
        }
        float f18 = z16 ? oVar4.f316219g - oVar6.f316219g : oVar6.f316219g - oVar4.f316219g;
        if (fVar == f.LEFT || fVar == fVar2) {
            fL = f18 - gVar.f316133b.l();
            f16 = gVar.f316133b.V;
        } else {
            fL = f18 - gVar.f316133b.h();
            f16 = gVar.f316133b.W;
        }
        int iB = gVar.b();
        int iB2 = this.f316221i.f316215c.b();
        g gVar2 = gVar.f316135d;
        o oVar8 = this.f316221i;
        if (gVar2 == oVar8.f316215c.f316135d) {
            f16 = 0.5f;
            iB2 = 0;
        } else {
            i17 = iB;
        }
        float f19 = i17;
        float f26 = iB2;
        float f27 = (fL - f19) - f26;
        if (z16) {
            oVar8.f316219g = oVar8.f316216d.f316219g + f26 + (f27 * f16);
            this.f316219g = (this.f316216d.f316219g - f19) - (f27 * (1.0f - f16));
        } else {
            this.f316219g = this.f316216d.f316219g + f19 + (f27 * f16);
            oVar8.f316219g = (oVar8.f316216d.f316219g - f26) - (f27 * (1.0f - f16));
        }
        b();
        this.f316221i.b();
    }

    public void f(n3.f fVar) {
        n3.j jVar = this.f316215c.f316140i;
        o oVar = this.f316218f;
        if (oVar == null) {
            fVar.e(jVar, (int) (this.f316219g + 0.5f));
        } else {
            fVar.d(jVar, fVar.j(oVar.f316215c), (int) (this.f316219g + 0.5f), 6);
        }
    }

    public void g(int i16, o oVar, int i17) {
        this.f316220h = i16;
        this.f316216d = oVar;
        this.f316217e = i17;
        oVar.a(this);
    }

    public void h(o oVar, int i16) {
        this.f316216d = oVar;
        this.f316217e = i16;
        oVar.a(this);
    }

    public void i(o oVar, int i16, p pVar) {
        this.f316216d = oVar;
        oVar.a(this);
        this.f316222j = pVar;
        this.f316223k = i16;
        pVar.a(this);
    }

    public void j() {
        this.f316227b = 0;
        this.f316226a.clear();
        this.f316216d = null;
        this.f316217e = 0.0f;
        this.f316222j = null;
        this.f316223k = 1;
        this.f316224l = null;
        this.f316218f = null;
        this.f316219g = 0.0f;
        this.f316221i = null;
        this.f316220h = 0;
    }

    public void k(o oVar, float f16) {
        int i16 = this.f316227b;
        if (i16 == 0 || !(this.f316218f == oVar || this.f316219g == f16)) {
            this.f316218f = oVar;
            this.f316219g = f16;
            if (i16 == 1) {
                c();
            }
            b();
        }
    }

    public String l(int i16) {
        return i16 == 1 ? "DIRECT" : i16 == 2 ? "CENTER" : i16 == 3 ? "MATCH" : i16 == 4 ? "CHAIN" : i16 == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public String toString() {
        int i16 = this.f316227b;
        g gVar = this.f316215c;
        if (i16 != 1) {
            return "{ " + gVar + " UNRESOLVED} type: " + l(this.f316220h);
        }
        if (this.f316218f == this) {
            return "[" + gVar + ", RESOLVED: " + this.f316219g + "]  type: " + l(this.f316220h);
        }
        return "[" + gVar + ", RESOLVED: " + this.f316218f + ":" + this.f316219g + "] type: " + l(this.f316220h);
    }
}
