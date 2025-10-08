package d81;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f208953d;

    public k(n nVar) {
        this.f208953d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f208953d;
        if (nVar.f208958f) {
            return;
        }
        m2.j("MicroMsg.AppBrand.HTMLVConsoleView", "destroy hash[%d]", Integer.valueOf(nVar.hashCode()));
        nVar.f208961i.getClass();
        nVar.getViewWV().stopLoading();
        nVar.f(a3.f181960a);
        if (!nVar.getViewWV().f197979x) {
            nVar.getViewWV().destroy();
        }
        nVar.f208964o.clear();
        nVar.f208958f = true;
    }
}
