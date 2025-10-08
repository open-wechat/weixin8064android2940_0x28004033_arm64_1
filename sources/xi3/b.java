package xi3;

import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import di5.l;
import di5.p;
import kotlin.jvm.internal.o;
import lc0.u;
import lc0.y;
import lm0.c;
import pm0.e;
import wm4.k4;
import wm4.y3;

/* loaded from: classes13.dex */
public class b extends e {

    /* renamed from: t */
    public rm0.a f424024t;

    /* renamed from: u */
    public rm0.a f424025u;

    /* renamed from: v */
    public k4 f424026v;

    /* renamed from: w */
    public c f424027w;

    /* renamed from: x */
    public XEffectConfig f424028x;

    /* renamed from: y */
    public p f424029y;

    public b(int i16) {
        super(1, i16);
        this.f424028x = new XEffectConfig();
    }

    @Override // pm0.c
    public rm0.a f() {
        rm0.c cVar = new rm0.c(this.f328709a, this.f328710b, this.f328711c, this.f328712d, 2, this.f328714f);
        this.f424024t = cVar;
        cVar.f346945o = true;
        rm0.a aVar = this.f424025u;
        if (aVar != null) {
            aVar.n();
        }
        int i16 = this.f328711c;
        int i17 = this.f328712d;
        this.f424025u = new rm0.e(i16, i17, i16, i17, this.f328713e, 1);
        k4 k4Var = this.f424026v;
        if (k4Var != null) {
            k4Var.o();
        }
        k4 k4Var2 = new k4(0, false, false, false, false, false, u.f297415m, null, false, 447, null);
        this.f424026v = k4Var2;
        k4Var2.G(this.f424028x);
        k4 k4Var3 = this.f424026v;
        if (k4Var3 != null) {
            k4Var3.g(null, 0.0f);
        }
        k4 k4Var4 = this.f424026v;
        if (k4Var4 != null) {
            k4Var4.I(false);
        }
        k4 k4Var5 = this.f424026v;
        if (k4Var5 != null) {
            k4Var5.K(this.f328711c, this.f328712d);
        }
        c cVar2 = this.f424027w;
        if (cVar2 != null) {
            cVar2.close();
        }
        this.f424027w = lm0.b.b(true, 16L);
        return cVar;
    }

    @Override // pm0.c
    public c g() {
        return this.f424027w;
    }

    @Override // pm0.c
    public int h() {
        rm0.a aVar = this.f424025u;
        if (aVar != null) {
            return aVar.f346955y;
        }
        return 0;
    }

    @Override // pm0.c
    public int i() {
        rm0.a aVar = this.f424025u;
        if (aVar != null) {
            return aVar.f346954x;
        }
        return 0;
    }

    @Override // pm0.c
    public void n(boolean z16) {
        super.n(z16);
        rm0.a aVar = this.f424025u;
        if (aVar != null) {
            aVar.n();
        }
        this.f424025u = null;
        k4 k4Var = this.f424026v;
        if (k4Var != null) {
            k4Var.o();
        }
        this.f424026v = null;
        c cVar = this.f424027w;
        if (cVar != null) {
            cVar.close();
        }
        this.f424027w = null;
    }

    @Override // pm0.c
    public void p() {
        c cVar;
        super.p();
        rm0.a aVar = this.f424024t;
        if (aVar == null || (cVar = aVar.f346939i) == null) {
            return;
        }
        k4 k4Var = this.f424026v;
        if (k4Var != null) {
            y3 y3Var = k4.R;
            y.a(k4Var, cVar.f298746e, false, 0, false, 8, null);
        }
        c cVar2 = this.f424027w;
        if (cVar2 != null) {
            c.b(cVar2, this.f328711c, this.f328712d, 0, null, 0, 0, 60, null);
        }
        c cVar3 = this.f424027w;
        if (cVar3 != null) {
            k4 k4Var2 = this.f424026v;
            Integer numValueOf = k4Var2 != null ? Integer.valueOf(k4.z(k4Var2, cVar, cVar3, 0L, 0, false, false, 60, null)) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                cVar = cVar3;
            }
        }
        rm0.a aVar2 = this.f424025u;
        if (aVar2 != null) {
            ((rm0.e) aVar2).H = cVar.f298746e;
        }
        if (aVar2 != null) {
            aVar2.o();
        }
    }

    @Override // pm0.c
    public void q(l listener) {
        o.g(listener, "listener");
        rm0.a aVar = this.f424025u;
        if (aVar == null) {
            return;
        }
        aVar.f346948r = listener;
    }

    @Override // pm0.c
    public void s() {
        rm0.a aVar = this.f424025u;
        if (aVar != null) {
            aVar.f346952v = true;
        }
    }

    @Override // pm0.c
    public void t(int i16, int i17) {
        super.t(i16, i17);
        rm0.a aVar = this.f424025u;
        if (aVar != null) {
            aVar.w(this.f328711c, this.f328712d);
        }
        rm0.a aVar2 = this.f424025u;
        if (aVar2 != null) {
            aVar2.u(this.f328711c, this.f328712d);
        }
        k4 k4Var = this.f424026v;
        if (k4Var != null) {
            k4Var.K(this.f328711c, this.f328712d);
        }
        p pVar = this.f424029y;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }
}
