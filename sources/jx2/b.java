package jx2;

import com.tencent.mm.plugin.gwallet.GWalletQueryProvider;
import com.tencent.mm.sdk.platformtools.m2;
import kx2.i;
import kx2.j;
import rg0.j1;

/* loaded from: classes11.dex */
public class b implements kx2.g {

    /* renamed from: a */
    public final /* synthetic */ GWalletQueryProvider f284477a;

    public b(GWalletQueryProvider gWalletQueryProvider) {
        this.f284477a = gWalletQueryProvider;
    }

    @Override // kx2.g
    public void a(j jVar) {
        if (jVar.f294489a == 0) {
            j1.e().g(new a(this));
            return;
        }
        m2.e("MicroMsg.GWalletQueryProvider", "Problem setting up in-app billing: " + jVar, null);
        GWalletQueryProvider gWalletQueryProvider = this.f284477a;
        gWalletQueryProvider.f133774f = false;
        i iVar = gWalletQueryProvider.f133772d;
        if (iVar != null) {
            iVar.d();
        }
        gWalletQueryProvider.f133772d = null;
    }
}
