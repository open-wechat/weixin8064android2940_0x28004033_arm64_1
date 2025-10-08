package bz1;

import bv4.n0;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderNearBy;
import com.tencent.mm.plugin.report.service.c1;
import ru0.p;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExtControlProviderNearBy f18707d;

    public g(ExtControlProviderNearBy extControlProviderNearBy) {
        this.f18707d = extControlProviderNearBy;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtControlProviderNearBy extControlProviderNearBy = this.f18707d;
        if (extControlProviderNearBy.f94361q == null) {
            ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
            extControlProviderNearBy.f94361q = p.d();
        }
        ((p) extControlProviderNearBy.f94361q).j(extControlProviderNearBy.f94369y, true, false, false);
        c1.e(22, 10);
    }
}
