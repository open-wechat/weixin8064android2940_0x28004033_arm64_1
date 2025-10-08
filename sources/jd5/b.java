package jd5;

import android.util.SparseArray;
import gd5.h;
import gd5.l;
import ld5.c;
import md5.d;
import pd5.e;
import qd5.j0;
import qd5.m;
import qd5.p0;
import qd5.t0;
import qd5.y;

/* loaded from: classes15.dex */
public abstract class b {
    public static void a() {
        SparseArray sparseArrayA = d.b().a();
        int size = sparseArrayA.size();
        for (int i16 = 0; i16 < size; i16++) {
            dd5.a.s((String) sparseArrayA.valueAt(i16), false);
        }
        dd5.a.r();
    }

    public static void b() {
        if (!d.b().d() || dd5.a.q()) {
            return;
        }
        hd5.b bVar = dd5.a.f210295c;
        if (bVar == null) {
            h.b("Soter.SoterCore", "soter: triggerConnecting IMPL is null, not support soter", new Object[0]);
        } else {
            bVar.s();
        }
    }

    public static boolean c() {
        return d.b().d() && d.b().e();
    }

    public static void d(ld5.b bVar, boolean z16, e eVar) {
        h.c("Soter.SoterWrapperApi", "soter: starting prepare ask key. ", new Object[0]);
        p0 p0Var = new p0(eVar, z16);
        p0Var.f335722a = bVar;
        if (m.c().a(p0Var, new c())) {
            return;
        }
        h.a("Soter.SoterWrapperApi", "soter: add prepareAppSecureKey task failed.", new Object[0]);
    }

    public static void e(ld5.b bVar, boolean z16, boolean z17, int i16, e eVar, e eVar2) {
        h.c("Soter.SoterWrapperApi", "soter: starting prepare auth key: %d", Integer.valueOf(i16));
        t0 t0Var = new t0(i16, eVar, eVar2, z16, z17);
        t0Var.f335722a = bVar;
        if (m.c().a(t0Var, new c())) {
            return;
        }
        h.a("Soter.SoterWrapperApi", "soter: add prepareAuthKey task failed.", new Object[0]);
    }

    public static boolean f(int i16) {
        boolean zD = d.b().d();
        String str = (String) d.b().a().get(i16);
        if (zD && !l.b(str)) {
            return dd5.a.s(str, false).f237616a == 0;
        }
        if (zD) {
            h.f("Soter.SoterWrapperApi", "soter: scene not registered in init. please make sure", new Object[0]);
            return false;
        }
        h.f("Soter.SoterWrapperApi", "soter: not initialized yet", new Object[0]);
        return false;
    }

    public static void g(ld5.b bVar, qd5.c cVar) {
        h.c("Soter.SoterWrapperApi", "soter: request authorize provide challenge. scene: %d", Integer.valueOf(cVar.f335703a));
        int i16 = cVar.f335706d;
        if (i16 == 1 || i16 == 2) {
            j0 j0Var = new j0(cVar);
            j0Var.f335722a = bVar;
            if (m.c().a(j0Var, new ld5.a())) {
                return;
            }
            h.a("Soter.SoterWrapperApi", "soter: add 2.0 requestAuthorizeAndSign task failed.", new Object[0]);
            return;
        }
        y yVar = new y(cVar);
        yVar.f335722a = bVar;
        if (m.c().a(yVar, new ld5.a())) {
            return;
        }
        h.a("Soter.SoterWrapperApi", "soter: add 1.0 requestAuthorizeAndSign task failed.", new Object[0]);
    }
}
