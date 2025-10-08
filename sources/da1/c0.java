package da1;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public class c0 implements o {

    /* renamed from: a */
    public final /* synthetic */ String f209367a;

    /* renamed from: b */
    public final /* synthetic */ h f209368b;

    /* renamed from: c */
    public final /* synthetic */ f0 f209369c;

    public c0(f0 f0Var, String str, h hVar) {
        this.f209369c = f0Var;
        this.f209367a = str;
        this.f209368b = hVar;
    }

    @Override // da1.o
    public void a(WxaPkgLoadProgress wxaPkgLoadProgress) {
        m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "hy: on load module progress %s", wxaPkgLoadProgress);
        Set setC = this.f209369c.f209382e.c(this.f209367a);
        if (setC == null) {
            return;
        }
        Iterator it = setC.iterator();
        while (it.hasNext()) {
            b bVar = ((e0) it.next()).f209375b;
            if (bVar != null) {
                bVar.a(wxaPkgLoadProgress);
            }
        }
    }

    @Override // da1.o
    public void b(boolean z16, List list) {
        m2.j("MicroMsg.AppBrand.RuntimeModularizingHelper[modularizing]", "onLoad, module(%s) succeed(%b)", this.f209367a, Boolean.valueOf(z16));
        this.f209368b.a(new b0(this, z16, list));
    }
}
