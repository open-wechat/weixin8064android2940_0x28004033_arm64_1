package v14;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes4.dex */
public final class v {
    public v(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        p14.e eVar = (p14.e) ((q14.f) n0.c(q14.f.class));
        eVar.getClass();
        String str = a3.f181960a.getCacheDir().getAbsolutePath() + '/' + eVar.f323697d;
        kotlin.jvm.internal.o.f(str, "getAccStoryCachePath(...)");
        return str;
    }

    public final String b() {
        String strAa = ((p14.e) ((q14.f) n0.c(q14.f.class))).aa();
        kotlin.jvm.internal.o.f(strAa, "getAccStoryPath(...)");
        return strAa;
    }

    public final w c() {
        w wVar = (w) n0.c(w.class);
        kotlin.jvm.internal.o.d(wVar);
        return wVar;
    }

    public final xu4.a0 d() {
        w wVarC = c();
        xu4.a0 a0Var = wVarC.f377891s;
        if (a0Var == null) {
            synchronized (this) {
                w.aa(wVarC);
                a0Var = wVarC.f377891s;
            }
        }
        kotlin.jvm.internal.o.d(a0Var);
        return a0Var;
    }

    public final String e() {
        String str = (String) j1.u().d().l(2, null);
        if (str == null) {
            v vVar = w.f377876t;
            StringBuilder sb6 = new StringBuilder("error getSelfName ");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.j("MicroMsg.StoryCore", sb6.toString(), null);
        }
        return str == null ? "" : str;
    }

    public final e24.a f() {
        j1.b().c();
        if (c().f377884i == null) {
            c().f377884i = new e24.a(d());
        }
        e24.a aVar = c().f377884i;
        kotlin.jvm.internal.o.d(aVar);
        return aVar;
    }

    public final e24.g g() {
        j1.b().c();
        if (c().f377882g == null) {
            c().f377882g = new e24.g(d());
        }
        e24.g gVar = c().f377882g;
        kotlin.jvm.internal.o.d(gVar);
        return gVar;
    }

    public final e24.i h() {
        j1.b().c();
        if (c().f377886n == null) {
            c().f377886n = new e24.i(d());
        }
        e24.i iVar = c().f377886n;
        kotlin.jvm.internal.o.d(iVar);
        return iVar;
    }

    public final e24.l i() {
        j1.b().c();
        if (c().f377881f == null) {
            c().f377881f = new e24.l(d());
        }
        e24.l lVar = c().f377881f;
        kotlin.jvm.internal.o.d(lVar);
        return lVar;
    }

    public final f0 j() {
        j1.b().c();
        if (c().f377888p == null) {
            c().f377888p = new f0();
        }
        f0 f0Var = c().f377888p;
        kotlin.jvm.internal.o.d(f0Var);
        return f0Var;
    }

    public final e24.p k() {
        j1.b().c();
        if (c().f377885m == null) {
            c().f377885m = new e24.p(d());
        }
        e24.p pVar = c().f377885m;
        kotlin.jvm.internal.o.d(pVar);
        return pVar;
    }

    public final q3 l() {
        q3 q3VarD = j1.e().d();
        kotlin.jvm.internal.o.f(q3VarD, "getWorkerHandler(...)");
        return q3VarD;
    }

    public final fj0.d m() {
        j1.b().c();
        if (c().f377887o == null) {
            c().f377887o = new y14.f();
        }
        y14.f fVar = c().f377887o;
        kotlin.jvm.internal.o.d(fVar);
        return fVar.f428746a;
    }
}
