package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class ca implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public boolean f170147d = false;

    /* renamed from: e */
    public boolean f170148e = false;

    /* renamed from: f */
    public ba f170149f;

    /* renamed from: g */
    public aa f170150g;

    public void a(Intent intent) {
        jf4.u uVar = new jf4.u();
        rg0.j1.i();
        rg0.j1.n().f345592b.g(uVar);
        aa aaVar = this.f170150g;
        if (aaVar != null) {
            aaVar.agree(intent);
        }
    }

    public void b() {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2541, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2791, this);
    }

    public void c() {
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2541, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2791, this);
    }

    public void d(aa aaVar, boolean z16) {
        this.f170150g = aaVar;
        rg0.j1.i();
        boolean zBooleanValue = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_AGREE_PAY_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
        if (!this.f170148e && zBooleanValue) {
            aaVar.nothing();
            return;
        }
        boolean z17 = this.f170147d;
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPayAgreementsHelper", "showProtoCol isShow %s", Boolean.valueOf(z17));
            aaVar.nothing();
        } else {
            if (!z16) {
                aaVar.nothing();
                return;
            }
            this.f170147d = true;
            jf4.k kVar = new jf4.k();
            rg0.j1.i();
            rg0.j1.n().f345592b.g(kVar);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof jf4.k)) {
            if ((n1Var instanceof jf4.u) && i16 == 0 && i17 == 0) {
                if (!this.f170148e) {
                    rg0.j1.i();
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_AGREE_PAY_BOOLEAN_SYNC, Boolean.TRUE);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPayAgreementsHelper", "agree Ok!", null);
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            jf4.k kVar = (jf4.k) n1Var;
            rf4.d2.a();
            String str2 = kVar.f279701f;
            if (this.f170148e) {
                Intent intent = new Intent();
                intent.putExtra("agreement_content", kVar.f279701f);
                oq4.l.n(this.f170149f.getContext(), "wallet_core", ".ui.ShowWxPayAgreementsUI", intent, this.f170149f.getShowAgreenRequestCode());
            } else if (rf4.d2.a() && kVar.f279702g) {
                Intent intent2 = new Intent();
                intent2.putExtra("agreement_content", kVar.f279701f);
                oq4.l.n(this.f170149f.getContext(), "wallet_core", ".ui.ShowWxPayAgreementsUI", intent2, this.f170149f.getShowAgreenRequestCode());
            } else {
                aa aaVar = this.f170150g;
                if (aaVar != null) {
                    aaVar.nothing();
                }
            }
        }
    }
}
