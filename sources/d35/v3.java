package d35;

import nt0.kc;

/* loaded from: classes.dex */
public final class v3 implements com.tencent.mm.pluginsdk.ui.h2, com.tencent.mm.pluginsdk.ui.i2, com.tencent.mm.pluginsdk.ui.g2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f207987d;

    public v3(j4 j4Var) {
        this.f207987d = j4Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.i2
    public void F3(boolean z16) {
        ft4.f fVarD3;
        String string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactSearchMvvmListUIC", "onFoucusChange " + z16, null);
        j4 j4Var = this.f207987d;
        ft4.f fVarD32 = j4Var.D3();
        if (fVarD32 != null) {
            String searchContent = j4Var.J3().b().getSearchContent();
            if (searchContent == null || (string = wk5.n0.q0(searchContent).toString()) == null) {
                string = "";
            }
            fVarD32.v(new x25.u(z16, string, new t3(j4Var)));
        }
        if (!z16 || (fVarD3 = j4Var.D3()) == null) {
            return;
        }
        fVarD3.v(new x25.j());
    }

    @Override // com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        ft4.f fVarD3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactSearchMvvmListUIC", "onSelectChange " + i16 + ' ' + str, null);
        if (i16 != 1 || str == null || (fVarD3 = this.f207987d.D3()) == null) {
            return;
        }
        fVarD3.v(new x25.v0(str));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h2
    public void U4(String str) {
        String string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactSearchMvvmListUIC", "onSearchTextChange " + str, null);
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        String str2 = kc.c() + '_' + string;
        j4 j4Var = this.f207987d;
        ft4.f fVarD3 = j4Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.w(str2, string, new u3(j4Var)));
        }
        ft4.f fVarD32 = j4Var.D3();
        if (fVarD32 != null) {
            fVarD32.v(new x25.j());
        }
    }
}
