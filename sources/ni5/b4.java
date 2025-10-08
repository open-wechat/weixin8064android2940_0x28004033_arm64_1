package ni5;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes14.dex */
public abstract class b4 {

    /* renamed from: a */
    public static final ConcurrentMap f311629a = new ConcurrentHashMap();

    public static final yi5.k a(Class cls) {
        jk5.u uVar;
        Throwable th6;
        vi5.b bVarM;
        vi5.f fVarM;
        kotlin.jvm.internal.o.g(cls, "<this>");
        ClassLoader classLoaderD = zi5.i.d(cls);
        p4 p4Var = new p4(classLoaderD);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f311629a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(p4Var);
        if (weakReference != null) {
            yi5.k kVar = (yi5.k) weakReference.get();
            if (kVar != null) {
                return kVar;
            }
            concurrentHashMap.remove(p4Var, weakReference);
        }
        yi5.h hVar = new yi5.h(classLoaderD);
        ClassLoader classLoader = oh5.f0.class.getClassLoader();
        kotlin.jvm.internal.o.f(classLoader, "getClassLoader(...)");
        yi5.h hVar2 = new yi5.h(classLoader);
        yi5.d dVar = new yi5.d(classLoaderD);
        String moduleName = "runtime module for " + classLoaderD;
        yi5.j jVar = yi5.j.f437117b;
        yi5.m mVar = yi5.m.f437121a;
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        jk5.u uVar2 = new jk5.u("DeserializationComponentsForJava.ModuleData");
        si5.o oVar = new si5.o(uVar2, si5.j.f356712d);
        wi5.x0 x0Var = new wi5.x0(sj5.g.m("<" + moduleName + '>'), uVar2, oVar, null, null, null, 56, null);
        jk5.z zVar = uVar2.f280826a;
        zVar.lock();
        try {
            if (oVar.f337499a != null) {
                uVar = uVar2;
                th6 = null;
                try {
                    throw new AssertionError("Built-ins module is already set: " + oVar.f337499a + " (attempting to reset to " + x0Var + ")");
                } catch (Throwable th7) {
                    th = th7;
                    try {
                        ((jk5.j) uVar.f280827b).a(th);
                        throw th6;
                    } catch (Throwable th8) {
                        zVar.unlock();
                        throw th8;
                    }
                }
            }
            oVar.f337499a = x0Var;
            zVar.unlock();
            oVar.f356722f = new si5.n(x0Var, true);
            lj5.x xVar = new lj5.x();
            fj5.p pVar = new fj5.p();
            ti5.c1 c1Var = new ti5.c1(uVar2, x0Var);
            lj5.x0 x0Var2 = lj5.x0.f298491a;
            dj5.u uVar3 = dj5.u.f212070a;
            p4 p4Var2 = p4Var;
            dj5.n nVar = dj5.n.f212063a;
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            dj5.k kVar2 = dj5.k.f212062a;
            ph5.p0 p0Var = ph5.p0.f327427d;
            ck5.b bVar = new ck5.b(uVar2, p0Var);
            ti5.b2 b2Var = ti5.b2.f364852a;
            bj5.b bVar2 = bj5.b.f16550a;
            qi5.v vVar = new qi5.v(x0Var, c1Var);
            cj5.k0 k0Var = cj5.k0.f24309d;
            cj5.e eVar = new cj5.e(k0Var);
            fj5.e eVar2 = fj5.e.f229890a;
            kj5.y0 y0Var = new kj5.y0(new kj5.j(eVar2));
            cj5.x xVar2 = cj5.x.f24374a;
            lk5.u.f298639b.getClass();
            lk5.v vVar2 = lk5.t.f298638b;
            fj5.k kVar3 = new fj5.k(new fj5.d(uVar2, dVar, hVar, xVar, uVar3, jVar, nVar, kVar2, bVar, mVar, pVar, x0Var2, b2Var, bVar2, x0Var, vVar, eVar, y0Var, xVar2, eVar2, vVar2, k0Var, new lj5.v(), null, 8388608, null));
            rj5.g jvmMetadataVersion = rj5.g.f346667g;
            kotlin.jvm.internal.o.g(jvmMetadataVersion, "jvmMetadataVersion");
            lj5.y yVar = new lj5.y(hVar, xVar);
            lj5.t tVar = new lj5.t(x0Var, c1Var, uVar2, hVar);
            tVar.f298482g = jvmMetadataVersion;
            gk5.r rVar = gk5.r.f248031a;
            gk5.p pVar2 = gk5.o.f248000a;
            List listC = ph5.b0.c(kk5.t.f291207a);
            qi5.o oVar2 = x0Var.f392444g;
            si5.o oVar3 = oVar2 instanceof si5.o ? (si5.o) oVar2 : null;
            gk5.i0 i0Var = gk5.i0.f247972a;
            lj5.z zVar2 = lj5.z.f298494a;
            if (oVar3 == null || (bVarM = oVar3.M()) == null) {
                bVarM = vi5.a.f382934a;
            }
            vi5.b bVar3 = bVarM;
            if (oVar3 == null || (fVarM = oVar3.M()) == null) {
                fVarM = vi5.e.f382936a;
            }
            gk5.q qVar = new gk5.q(uVar2, x0Var, rVar, yVar, tVar, kVar3, i0Var, jVar, bVar2, zVar2, p0Var, c1Var, pVar2, bVar3, fVarM, rj5.j.f346675b, vVar2, new ck5.b(uVar2, p0Var), listC, gk5.g0.f247965a);
            xVar.f298490a = qVar;
            bk5.c cVar = new bk5.c(kVar3, nVar);
            pVar.f229911a = cVar;
            si5.d0 d0Var = new si5.d0(uVar2, hVar2, x0Var, c1Var, oVar.M(), oVar.M(), rVar, vVar2, new ck5.b(uVar2, p0Var));
            List listU0 = ph5.z.u0(new wi5.x0[]{x0Var});
            ph5.r0 r0Var = ph5.r0.f327433d;
            x0Var.f392447m = new wi5.u0(listU0, r0Var, p0Var, r0Var);
            x0Var.f392448n = new wi5.u(ph5.c0.i(cVar.f16867a, d0Var), "CompositeProvider@RuntimeModuleData for " + x0Var);
            yi5.k kVar4 = new yi5.k(qVar, new yi5.a(xVar, hVar), null);
            while (true) {
                p4 p4Var3 = p4Var2;
                ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(p4Var3, new WeakReference(kVar4));
                if (weakReference2 == null) {
                    return kVar4;
                }
                yi5.k kVar5 = (yi5.k) weakReference2.get();
                if (kVar5 != null) {
                    return kVar5;
                }
                concurrentHashMap3.remove(p4Var3, weakReference2);
                p4Var2 = p4Var3;
                concurrentHashMap2 = concurrentHashMap3;
            }
        } catch (Throwable th9) {
            th = th9;
            uVar = uVar2;
            th6 = null;
        }
    }
}
