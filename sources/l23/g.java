package l23;

import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes8.dex */
public final class g implements f {

    /* renamed from: a, reason: collision with root package name */
    public final u3 f295328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f295329b;

    public g(o oVar, u3 pkg) {
        kotlin.jvm.internal.o.g(pkg, "pkg");
        this.f295329b = oVar;
        this.f295328a = pkg;
    }

    @Override // l23.f
    public int a() {
        a aVarK;
        long j16;
        if (!(this.f295328a instanceof com.tencent.mm.plugin.appbrand.appcache.r)) {
            return Integer.MAX_VALUE;
        }
        o oVar = this.f295329b;
        if (oVar.j()) {
            a aVarK2 = oVar.k();
            if (aVarK2 == null) {
                return 0;
            }
            j16 = aVarK2.f295315d;
        } else {
            if (!oVar.i() || (aVarK = oVar.k()) == null) {
                return 0;
            }
            j16 = aVarK.f295313b;
        }
        return (int) j16;
    }

    @Override // l23.f
    public t1 b() {
        n0 m0Var;
        u3 u3Var = this.f295328a;
        if (u3Var instanceof com.tencent.mm.plugin.appbrand.appcache.r) {
            m0Var = new l0(new i0(u3Var));
        } else {
            String strB = u3Var.b();
            kotlin.jvm.internal.o.f(strB, "getPkgPath(...)");
            m0Var = new m0(strB);
        }
        return o.h(this.f295329b, m0Var);
    }

    @Override // l23.f
    public g0 c(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        u3 u3Var = this.f295328a;
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        if (u3Var instanceof com.tencent.mm.plugin.appbrand.appcache.r) {
            return new j0(v3.a(u3Var, path));
        }
        String strB = u3Var.b();
        kotlin.jvm.internal.o.f(strB, "getPkgPath(...)");
        return new k0(strB, path);
    }

    @Override // l23.f
    public String d() throws Throwable {
        String strConcat;
        Map map = v3.f71598a;
        u3 u3Var = this.f295328a;
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        String strQ = w6.q(u3Var.b());
        if (strQ != null && (strConcat = "MD5_".concat(strQ)) != null) {
            return strConcat;
        }
        StringBuilder sb6 = new StringBuilder("REV_");
        byte[] bytes = (com.tencent.mm.sdk.platformtools.z.f182620e + u3Var.b()).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        return sb6.toString();
    }
}
