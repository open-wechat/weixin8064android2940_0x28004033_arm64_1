package da1;

import com.tencent.mm.plugin.appbrand.appcache.a4;
import com.tencent.mm.plugin.appbrand.appcache.gb;
import com.tencent.mm.plugin.appbrand.appcache.jb;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f209364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f209365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f209366f;

    public b0(c0 c0Var, boolean z16, List list) {
        this.f209366f = c0Var;
        this.f209364d = z16;
        this.f209365e = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f209366f;
        if (c0Var.f209369c.f209383f.q0()) {
            m2.e("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "onLoad with module(%s) but runtime(%s) destroyed", c0Var.f209367a, c0Var.f209369c.f209383f.toString());
            return;
        }
        boolean z16 = this.f209364d;
        if (z16) {
            ge.n nVar = c0Var.f209369c.f209383f;
            kotlin.jvm.internal.o.g(nVar, "<this>");
            a4 a4VarO = u9.o(nVar, false);
            u9 u9Var = a4VarO instanceof u9 ? (u9) a4VarO : null;
            Object obj = u9Var != null ? u9Var.f71590a : null;
            jb jbVar = obj instanceof jb ? (jb) obj : null;
            if (jbVar == null) {
                m2.e("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "onLoad with module(%s) but runtime(%s) has no reader", c0Var.f209367a, c0Var.f209369c.f209383f.toString());
                return;
            }
            List _pkgList = this.f209365e;
            kotlin.jvm.internal.o.g(_pkgList, "_pkgList");
            if (!jbVar.f71230h) {
                jbVar.p(new gb(new LinkedList(_pkgList), jbVar));
            }
            if (!c0Var.f209369c.f209383f.P().f258357s.booleanValue()) {
                c0Var.f209369c.f209383f.R1();
            }
        }
        f0.f(c0Var.f209369c, c0Var.f209367a, z16 ? f.OK : f.FAIL);
    }
}
