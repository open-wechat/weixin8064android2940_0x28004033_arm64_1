package da1;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class f0 implements g, n {

    /* renamed from: d */
    public final Set f209381d = new HashSet();

    /* renamed from: e */
    public final zc1.a0 f209382e = new zc1.a0();

    /* renamed from: f */
    public final ge.n f209383f;

    public f0(ge.n nVar) {
        this.f209383f = nVar;
    }

    public static void f(f0 f0Var, String str, f fVar) {
        synchronized (f0Var.f209381d) {
            ((HashSet) f0Var.f209381d).remove(str);
        }
        Set setF = f0Var.f209382e.f(str);
        if (setF == null) {
            m2.e("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "markLoadingFinished %s, result %s, get null callbackSet, maybe canceled by user before", str, fVar.name());
            return;
        }
        Iterator it = setF.iterator();
        while (it.hasNext()) {
            c cVar = ((e0) it.next()).f209374a;
            if (cVar != null) {
                cVar.b(fVar);
            }
        }
    }

    @Override // da1.g
    public void a(String str, c cVar, b bVar, boolean z16) {
        k(str, cVar, bVar, z16, null);
    }

    @Override // da1.g
    public a b() {
        return new z(this);
    }

    @Override // da1.g
    public void c(String str, c cVar) {
        d0 d0Var = new d0(null);
        d0Var.f209371a = true;
        d0Var.f209372b = true;
        d0Var.f209373c = n.f209398a;
        if (this.f209383f.q0()) {
            m2.e("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModule with path(%s), but runtime(%s) finished", str, this.f209383f.f70470m);
            if (cVar != null) {
                cVar.b(f.FAIL);
                return;
            }
            return;
        }
        zc1.e0 e0Var = new zc1.e0();
        ModulePkgInfo modulePkgInfoI = x8.K0(str) ? this.f209383f.i0().f258277r : i(str);
        e0Var.f443487a = modulePkgInfoI;
        if (h(modulePkgInfoI)) {
            m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModule appId:%s path:%s, module:%s, options:%b, [loaded]", this.f209383f.f70470m, str, ((ModulePkgInfo) e0Var.f443487a).name, d0Var);
            if (cVar != null) {
                if (d0Var.f209372b) {
                    j(((ModulePkgInfo) e0Var.f443487a).name, "options.injectModuleJS");
                }
                cVar.b(f.OK);
                return;
            }
        }
        zc1.e0 e0Var2 = new zc1.e0();
        PBool pBool = new PBool();
        if (d0Var.f209371a) {
            this.f209383f.g1(new u(this, pBool, e0Var, e0Var2));
        }
        m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModule, appId:%s path:%s, module:%s, options:%b [do loadOrAddPendingCallback]", this.f209383f.f70470m, str, ((ModulePkgInfo) e0Var.f443487a).name, d0Var);
        l((ModulePkgInfo) e0Var.f443487a, new w(this, cVar, pBool, d0Var, e0Var, e0Var2), true, new x(this, e0Var, null, e0Var2), d0Var.f209373c, null);
    }

    @Override // da1.g
    public String d(String str) {
        return i(str).name;
    }

    @Override // da1.g
    public boolean e() {
        return true;
    }

    public final void g(String str, c cVar, b bVar) {
        boolean zContains;
        if (cVar == null && bVar == null) {
            return;
        }
        synchronized (this.f209381d) {
            zContains = ((HashSet) this.f209381d).contains(str);
        }
        if (!zContains) {
            if (h(x8.K0(str) ? this.f209383f.i0().f258277r : i(str))) {
                if (cVar != null) {
                    cVar.b(f.OK);
                    return;
                }
                return;
            }
        }
        this.f209382e.d(str, new e0(cVar, bVar));
    }

    public final boolean h(ModulePkgInfo modulePkgInfo) {
        boolean z16 = !x8.K0(modulePkgInfo.pkgPath) && w6.k(modulePkgInfo.pkgPath);
        if (z16) {
            if (!modulePkgInfo.independent) {
                j(ModulePkgInfo.MAIN_MODULE_NAME, "checkModuleLoaded");
            }
            j(modulePkgInfo.name, "checkModuleLoaded");
        }
        return z16;
    }

    public ModulePkgInfo i(String pathOrModule) {
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f209383f.i0().f258277r;
        if (!x8.K0(pathOrModule) && !ModulePkgInfo.MAIN_MODULE_NAME.equals(pathOrModule)) {
            u9.o(this.f209383f, false).j();
            LinkedList linkedList = wxaPkgWrappingInfo.f71039g;
            kotlin.jvm.internal.o.g(linkedList, "<this>");
            kotlin.jvm.internal.o.g(pathOrModule, "pathOrModule");
            ModulePkgInfo modulePkgInfo = (ModulePkgInfo) h0.b(linkedList, pathOrModule, "findModuleInfoByResourcePath", false, 4, null);
            if (modulePkgInfo != null) {
                return modulePkgInfo;
            }
        }
        return wxaPkgWrappingInfo;
    }

    public final void j(String str, String str2) {
        r rVar = (r) this.f209383f.g0();
        if (rVar == null) {
            return;
        }
        m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "injectServiceScriptSafe appId:%s, module:%s, reason:%s ret:%b", this.f209383f.f70470m, str, str2, Boolean.valueOf(rVar.h(str)));
    }

    public final void k(String pathOrModuleName, c cVar, b bVar, boolean z16, String str) {
        ModulePkgInfo modulePkgInfo;
        if (TextUtils.isEmpty(pathOrModuleName)) {
            modulePkgInfo = null;
        } else {
            WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f209383f.i0().f258277r;
            kotlin.jvm.internal.o.g(pathOrModuleName, "pathOrModuleName");
            boolean zB = kotlin.jvm.internal.o.b(h0.b(ph5.b0.c(wxaPkgWrappingInfo), pathOrModuleName, "findModuleInfoByModuleName", false, 4, null), wxaPkgWrappingInfo);
            modulePkgInfo = wxaPkgWrappingInfo;
            if (!zB) {
                String pathOrModule = ModulePkgInfo.MAIN_MODULE_NAME.equals(pathOrModuleName) ? pathOrModuleName : k1.b(pathOrModuleName, false);
                u9.o(this.f209383f, false).j();
                LinkedList linkedList = wxaPkgWrappingInfo.f71039g;
                kotlin.jvm.internal.o.g(linkedList, "<this>");
                kotlin.jvm.internal.o.g(pathOrModule, "pathOrModule");
                modulePkgInfo = (ModulePkgInfo) h0.b(linkedList, pathOrModule, "findModuleInfoByModuleName", false, 4, null);
            }
        }
        ModulePkgInfo modulePkgInfo2 = modulePkgInfo;
        if (modulePkgInfo2 == null) {
            m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModuleByName, appId:%s, name:%s, injectModuleJS:%b, [not found]", this.f209383f.f70470m, pathOrModuleName, Boolean.valueOf(z16));
            if (cVar != null) {
                cVar.b(f.MODULE_NOT_FOUND);
                return;
            }
            return;
        }
        if (!h(modulePkgInfo2)) {
            m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModuleByName, appId:%s, name:%s, injectModuleJS:%b, [do loadOrAddPendingCallback]", this.f209383f.f70470m, pathOrModuleName, Boolean.valueOf(z16));
            l(modulePkgInfo2, new y(this, z16, modulePkgInfo2, cVar), true, bVar, n.f209400c, str);
            return;
        }
        m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModuleByName, appId:%s, name:%s, injectModuleJS:%b, [loaded]", this.f209383f.f70470m, pathOrModuleName, Boolean.valueOf(z16));
        if (z16) {
            j(modulePkgInfo2.name, "options.injectModuleJS");
        }
        if (cVar != null) {
            cVar.b(f.OK);
        }
    }

    public final void l(ModulePkgInfo modulePkgInfo, c cVar, boolean z16, b bVar, Executor executor, String str) {
        boolean zContains;
        String str2 = modulePkgInfo.name;
        boolean z17 = (ModulePkgInfo.MAIN_MODULE_NAME.equals(str2) || modulePkgInfo.independent || h(this.f209383f.i0().f258277r)) ? false : true;
        if (z16 && cVar != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str2);
            if (z17) {
                linkedList.add(ModulePkgInfo.MAIN_MODULE_NAME);
            }
            cVar.a(linkedList);
        }
        if (z17) {
            l(this.f209383f.i0().f258277r, null, false, null, executor, str);
        }
        m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "loadModule, name %s, independent %b, should ensure __APP__ %b", modulePkgInfo.name, Boolean.valueOf(modulePkgInfo.independent), Boolean.valueOf(z17));
        g(str2, cVar, bVar);
        synchronized (this.f209381d) {
            zContains = ((HashSet) this.f209381d).contains(str2);
            if (!zContains) {
                ((HashSet) this.f209381d).add(str2);
            }
        }
        if (zContains) {
            return;
        }
        h hVar = new h(2);
        if (z17) {
            g(ModulePkgInfo.MAIN_MODULE_NAME, new a0(this, hVar), null);
        } else {
            hVar.a(null);
        }
        q qVarB = p.f209401a.b(this.f209383f, this.f209383f.i0().f258277r.e(this.f209383f.f70470m, str2), str);
        qVarB.a(new c0(this, str2, hVar));
        qVarB.b(executor);
    }
}
