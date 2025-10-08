package q2;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class n0 {

    /* renamed from: a */
    public final w f332429a;

    /* renamed from: b */
    public boolean f332430b;

    /* renamed from: c */
    public boolean f332431c;

    /* renamed from: d */
    public boolean f332432d;

    /* renamed from: e */
    public boolean f332433e;

    /* renamed from: f */
    public boolean f332434f;

    /* renamed from: g */
    public boolean f332435g;

    /* renamed from: h */
    public w f332436h;

    /* renamed from: i */
    public final Map f332437i;

    public n0(w layoutNode) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        this.f332429a = layoutNode;
        this.f332430b = true;
        this.f332437i = new HashMap();
    }

    public static final void b(n0 n0Var, o2.a aVar, int i16, c1 c1Var) {
        float f16 = i16;
        long jA = z1.f.a(f16, f16);
        while (true) {
            jA = c1Var.A0(jA);
            c1Var = c1Var.f332355i;
            kotlin.jvm.internal.o.d(c1Var);
            if (kotlin.jvm.internal.o.b(c1Var, n0Var.f332429a.I)) {
                break;
            } else if (c1Var.b0().c().containsKey(aVar)) {
                float fE = c1Var.e(aVar);
                jA = z1.f.a(fE, fE);
            }
        }
        int iB = aVar instanceof o2.s ? fi5.d.b(z1.e.d(jA)) : fi5.d.b(z1.e.c(jA));
        Map map = n0Var.f332437i;
        if (((HashMap) map).containsKey(aVar)) {
            int iIntValue = ((Number) ph5.c1.g(map, aVar)).intValue();
            o2.s sVar = o2.d.f315975a;
            kotlin.jvm.internal.o.g(aVar, "<this>");
            iB = ((Number) aVar.f315957a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iB))).intValue();
        }
        ((HashMap) map).put(aVar, Integer.valueOf(iB));
    }

    public final boolean a() {
        return this.f332431c || this.f332433e || this.f332434f || this.f332435g;
    }

    public final void c() {
        n0 n0Var;
        n0 n0Var2;
        boolean zA = a();
        w wVar = this.f332429a;
        if (!zA) {
            w wVarN = wVar.n();
            if (wVarN == null) {
                return;
            }
            wVar = wVarN.f332501z.f332436h;
            if (wVar == null || !wVar.f332501z.a()) {
                w wVar2 = this.f332436h;
                if (wVar2 == null || wVar2.f332501z.a()) {
                    return;
                }
                w wVarN2 = wVar2.n();
                if (wVarN2 != null && (n0Var2 = wVarN2.f332501z) != null) {
                    n0Var2.c();
                }
                w wVarN3 = wVar2.n();
                wVar = (wVarN3 == null || (n0Var = wVarN3.f332501z) == null) ? null : n0Var.f332436h;
            }
        }
        this.f332436h = wVar;
    }
}
