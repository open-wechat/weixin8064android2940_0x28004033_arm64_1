package hj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.c3;
import kk5.e0;
import kk5.l2;
import kk5.o0;
import kk5.r1;
import kk5.y0;
import kk5.z0;
import kotlin.jvm.internal.o;
import lk5.l;
import lk5.v;
import ph5.b0;
import ph5.d0;
import ph5.n0;
import vj5.a0;
import vj5.c0;
import vj5.s;
import vj5.u;

/* loaded from: classes14.dex */
public final class k extends e0 implements y0 {
    public k(z0 z0Var, z0 z0Var2, boolean z16) {
        super(z0Var, z0Var2);
        if (z16) {
            return;
        }
        ((v) lk5.g.f298616a).b(z0Var, z0Var2);
    }

    public static final List F0(s sVar, o0 o0Var) throws IOException {
        List<l2> listU0 = o0Var.u0();
        ArrayList arrayList = new ArrayList(d0.q(listU0, 10));
        for (l2 typeProjection : listU0) {
            a0 a0Var = (a0) sVar;
            a0Var.getClass();
            o.g(typeProjection, "typeProjection");
            StringBuilder sb6 = new StringBuilder();
            n0.d0(b0.c(typeProjection), sb6, ", ", null, null, 0, null, new u(a0Var), 60, null);
            String string = sb6.toString();
            o.f(string, "toString(...)");
            arrayList.add(string);
        }
        return arrayList;
    }

    public static final String G0(String str, String str2) {
        if (!wk5.n0.z(str, '<', false, 2, null)) {
            return str;
        }
        return wk5.n0.n0(str, '<', null, 2, null) + '<' + str2 + '>' + wk5.n0.k0(str, '>', str);
    }

    @Override // kk5.c3
    public c3 A0(boolean z16) {
        return new k(this.f291144e.A0(z16), this.f291145f.A0(z16));
    }

    @Override // kk5.c3
    /* renamed from: B0 */
    public c3 y0(l kotlinTypeRefiner) {
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new k((z0) kotlinTypeRefiner.a(this.f291144e), (z0) kotlinTypeRefiner.a(this.f291145f), true);
    }

    @Override // kk5.c3
    public c3 C0(r1 newAttributes) {
        o.g(newAttributes, "newAttributes");
        return new k(this.f291144e.C0(newAttributes), this.f291145f.C0(newAttributes));
    }

    @Override // kk5.e0
    public z0 D0() {
        return this.f291144e;
    }

    @Override // kk5.e0
    public String E0(s renderer, c0 options) throws IOException {
        o.g(renderer, "renderer");
        o.g(options, "options");
        z0 z0Var = this.f291144e;
        String strV = renderer.v(z0Var);
        z0 z0Var2 = this.f291145f;
        String strV2 = renderer.v(z0Var2);
        if (options.c()) {
            return "raw (" + strV + ".." + strV2 + ')';
        }
        if (z0Var2.u0().isEmpty()) {
            return renderer.s(strV, strV2, ok5.c.e(this));
        }
        List listF0 = F0(renderer, z0Var);
        List listF02 = F0(renderer, z0Var2);
        String strE0 = n0.e0(listF0, ", ", null, null, 0, null, j.f262296d, 30, null);
        List listX0 = n0.X0(listF0, listF02);
        boolean z16 = true;
        if (!listX0.isEmpty()) {
            Iterator it = listX0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                oh5.l lVar = (oh5.l) it.next();
                String str = (String) lVar.f319907d;
                String str2 = (String) lVar.f319908e;
                if (!(o.b(str, wk5.n0.T(str2, "out ")) || o.b(str2, "*"))) {
                    z16 = false;
                    break;
                }
            }
        }
        if (z16) {
            strV2 = G0(strV2, strE0);
        }
        String strG0 = G0(strV, strE0);
        return o.b(strG0, strV2) ? strG0 : renderer.s(strG0, strV2, ok5.c.e(this));
    }

    @Override // kk5.e0, kk5.o0
    public dk5.s U() {
        ti5.j jVarI = w0().i();
        ti5.g gVar = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
        if (gVar != null) {
            dk5.s sVarH = gVar.H(new i(null, 1, null));
            o.f(sVarH, "getMemberScope(...)");
            return sVarH;
        }
        throw new IllegalStateException(("Incorrect classifier: " + w0().i()).toString());
    }

    @Override // kk5.o0
    public o0 y0(l kotlinTypeRefiner) {
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new k((z0) kotlinTypeRefiner.a(this.f291144e), (z0) kotlinTypeRefiner.a(this.f291145f), true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(z0 lowerBound, z0 upperBound) {
        this(lowerBound, upperBound, false);
        o.g(lowerBound, "lowerBound");
        o.g(upperBound, "upperBound");
    }
}
