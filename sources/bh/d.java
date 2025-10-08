package bh;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import yg.d3;
import yg.o2;
import yg.p2;
import yg.x2;

/* loaded from: classes11.dex */
public class d extends o2 {
    public d(g gVar, g gVar2, g gVar3) {
        super(gVar2, gVar3);
    }

    @Override // yg.o2
    public d3 a() {
        g gVar = new g();
        g gVar2 = (g) this.f436474a;
        x2 x2Var = gVar2.f15824g;
        g gVar3 = (g) this.f436475b;
        gVar.f15824g = p2.a(x2Var, gVar3.f15824g);
        gVar.f15826h = p2.a(gVar2.f15826h, gVar3.f15826h);
        gVar.f15828i = p2.a(gVar2.f15828i, gVar3.f15828i);
        gVar.f15830j = p2.a(gVar2.f15830j, gVar3.f15830j);
        gVar.f15832k = p2.a(gVar2.f15832k, gVar3.f15832k);
        gVar.f15834l = p2.a(gVar2.f15834l, gVar3.f15834l);
        gVar.f15836m = p2.a(gVar2.f15836m, gVar3.f15836m);
        gVar.f15838n = p2.a(gVar2.f15838n, gVar3.f15838n);
        gVar.f15840o = p2.a(gVar2.f15840o, gVar3.f15840o);
        gVar.f15842p = p2.a(gVar2.f15842p, gVar3.f15842p);
        gVar.f15844q = p2.a(gVar2.f15844q, gVar3.f15844q);
        gVar.f15846r = p2.a(gVar2.f15846r, gVar3.f15846r);
        gVar.f15848s = p2.a(gVar2.f15848s, gVar3.f15848s);
        gVar.f15850t = p2.a(gVar2.f15850t, gVar3.f15850t);
        gVar.f15852u = p2.a(gVar2.f15852u, gVar3.f15852u);
        gVar.f15854v = p2.a(gVar2.f15854v, gVar3.f15854v);
        gVar.f15856w = p2.a(gVar2.f15856w, gVar3.f15856w);
        gVar.f15858x = p2.a(gVar2.f15858x, gVar3.f15858x);
        gVar.f15860y = p2.a(gVar2.f15860y, gVar3.f15860y);
        gVar.B = p2.a(gVar2.B, gVar3.B);
        gVar.C = p2.a(gVar2.C, gVar3.C);
        gVar.D = p2.a(gVar2.D, gVar3.D);
        gVar.E = p2.a(gVar2.E, gVar3.E);
        gVar.F = p2.a(gVar2.F, gVar3.F);
        gVar.G = p2.a(gVar2.G, gVar3.G);
        gVar.H = p2.a(gVar2.H, gVar3.H);
        gVar.I = p2.a(gVar2.I, gVar3.I);
        gVar.f15814J = p2.a(gVar2.f15814J, gVar3.f15814J);
        gVar.K = p2.a(gVar2.K, gVar3.K);
        gVar.L = p2.a(gVar2.L, gVar3.L);
        gVar.M = p2.a(gVar2.M, gVar3.M);
        gVar.N = p2.a(gVar2.N, gVar3.N);
        gVar.O = p2.a(gVar2.O, gVar3.O);
        gVar.P = p2.a(gVar2.P, gVar3.P);
        gVar.Q = p2.a(gVar2.Q, gVar3.Q);
        gVar.R = p2.a(gVar2.R, gVar3.R);
        gVar.S = p2.a(gVar2.S, gVar3.S);
        gVar.T = p2.a(gVar2.T, gVar3.T);
        gVar.U = p2.a(gVar2.U, gVar3.U);
        gVar.V = p2.a(gVar2.V, gVar3.V);
        gVar.W = p2.a(gVar2.W, gVar3.W);
        gVar.X = p2.a(gVar2.X, gVar3.X);
        gVar.Y = p2.a(gVar2.Y, gVar3.Y);
        gVar.Z = p2.a(gVar2.Z, gVar3.Z);
        gVar.f15815a0 = p2.a(gVar2.f15815a0, gVar3.f15815a0);
        gVar.f15816b0 = p2.a(gVar2.f15816b0, gVar3.f15816b0);
        gVar.f15817c0 = p2.a(gVar2.f15817c0, gVar3.f15817c0);
        gVar.f15819d0 = p2.a(gVar2.f15819d0, gVar3.f15819d0);
        gVar.f15821e0 = p2.a(gVar2.f15821e0, gVar3.f15821e0);
        gVar.f15823f0 = p2.a(gVar2.f15823f0, gVar3.f15823f0);
        gVar.f15825g0 = p2.a(gVar2.f15825g0, gVar3.f15825g0);
        gVar.f15827h0 = p2.a(gVar2.f15827h0, gVar3.f15827h0);
        gVar.f15829i0 = p2.a(gVar2.f15829i0, gVar3.f15829i0);
        gVar.f15831j0 = p2.a(gVar2.f15831j0, gVar3.f15831j0);
        gVar.f15833k0 = p2.a(gVar2.f15833k0, gVar3.f15833k0);
        gVar.f15835l0 = p2.a(gVar2.f15835l0, gVar3.f15835l0);
        gVar.f15837m0 = p2.a(gVar2.f15837m0, gVar3.f15837m0);
        gVar.f15839n0 = p2.a(gVar2.f15839n0, gVar3.f15839n0);
        gVar.f15841o0 = p2.a(gVar2.f15841o0, gVar3.f15841o0);
        gVar.f15843p0 = p2.a(gVar2.f15843p0, gVar3.f15843p0);
        gVar.f15845q0 = p2.a(gVar2.f15845q0, gVar3.f15845q0);
        gVar.f15847r0 = p2.a(gVar2.f15847r0, gVar3.f15847r0);
        gVar.f15849s0 = p2.a(gVar2.f15849s0, gVar3.f15849s0);
        gVar.f15851t0 = p2.a(gVar2.f15851t0, gVar3.f15851t0);
        HashMap map = new HashMap();
        Iterator it = gVar3.f15853u0.entrySet().iterator();
        while (true) {
            long jLongValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            x2 x2Var2 = (x2) entry.getValue();
            x2 x2Var3 = (x2) gVar2.f15853u0.get(str);
            if (x2Var3 != null) {
                jLongValue = ((Long) x2Var3.f436542a).longValue();
            }
            map.put(str, p2.a(x2.b(Long.valueOf(jLongValue)), x2Var2));
        }
        gVar.f15853u0 = map;
        HashMap map2 = new HashMap();
        for (Map.Entry entry2 : gVar3.f15855v0.entrySet()) {
            String str2 = (String) entry2.getKey();
            x2 x2Var4 = (x2) entry2.getValue();
            x2 x2Var5 = (x2) gVar2.f15855v0.get(str2);
            map2.put(str2, p2.a(x2.b(Long.valueOf(x2Var5 != null ? ((Long) x2Var5.f436542a).longValue() : 0L)), x2Var4));
        }
        gVar.f15855v0 = map2;
        HashMap map3 = new HashMap();
        for (Map.Entry entry3 : gVar3.f15857w0.entrySet()) {
            String str3 = (String) entry3.getKey();
            x2 x2Var6 = (x2) entry3.getValue();
            x2 x2Var7 = (x2) gVar2.f15857w0.get(str3);
            map3.put(str3, p2.a(x2.b(Long.valueOf(x2Var7 != null ? ((Long) x2Var7.f436542a).longValue() : 0L)), x2Var6));
        }
        gVar.f15857w0 = map3;
        HashMap map4 = new HashMap();
        for (Map.Entry entry4 : gVar3.f15859x0.entrySet()) {
            String str4 = (String) entry4.getKey();
            x2 x2Var8 = (x2) entry4.getValue();
            x2 x2Var9 = (x2) gVar2.f15859x0.get(str4);
            map4.put(str4, p2.a(x2.b(Long.valueOf(x2Var9 != null ? ((Long) x2Var9.f436542a).longValue() : 0L)), x2Var8));
        }
        gVar.f15859x0 = map4;
        HashMap map5 = new HashMap();
        for (Map.Entry entry5 : gVar3.f15861y0.entrySet()) {
            String str5 = (String) entry5.getKey();
            x2 x2Var10 = (x2) entry5.getValue();
            x2 x2Var11 = (x2) gVar2.f15861y0.get(str5);
            map5.put(str5, p2.a(x2.b(Long.valueOf(x2Var11 != null ? ((Long) x2Var11.f436542a).longValue() : 0L)), x2Var10));
        }
        gVar.f15861y0 = map5;
        HashMap map6 = new HashMap();
        for (Map.Entry entry6 : gVar3.f15863z0.entrySet()) {
            String str6 = (String) entry6.getKey();
            x2 x2Var12 = (x2) entry6.getValue();
            x2 x2Var13 = (x2) gVar2.f15863z0.get(str6);
            map6.put(str6, p2.a(x2.b(Long.valueOf(x2Var13 != null ? ((Long) x2Var13.f436542a).longValue() : 0L)), x2Var12));
        }
        gVar.f15863z0 = map6;
        return gVar;
    }
}
