package com.tencent.mm.plugin.remittance.ui;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.ui.MMActivity;
import wq4.hv;

/* loaded from: classes10.dex */
public class RemittanceUI extends RemittanceNewBaseUI {

    /* renamed from: n2 */
    public static final /* synthetic */ int f148280n2 = 0;

    /* renamed from: m2 */
    public String f148281m2;

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void R6() {
        int i16 = this.f148134m;
        if (i16 == 0 || i16 == 2) {
            t7();
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.N) || com.tencent.mm.sdk.platformtools.x8.K0(this.P)) {
                jf4.k0.K(true, null, new e8(this));
            } else {
                jf4.k0.K(false, null, new g8(this));
            }
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.i(this.f148127h, this.X), false);
        }
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void S6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent) {
        T6(str, i16, str2, str3, str4, str5, str6, f2fDynamicStartPayEvent, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void T6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent, String str7) {
        String strL2;
        int i17;
        ee4.a aVar = this.f148121e;
        if (aVar != null) {
            aVar.b(3, Integer.valueOf(this.f148135n), Double.valueOf(this.f148123f));
        }
        int intExtra = getIntent().getIntExtra("pay_channel", -1);
        if (com.tencent.mm.sdk.platformtools.x8.N0(new String[0])) {
            strL2 = "";
        } else {
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(this.f148127h);
            if (d3VarQ != null) {
                strL2 = d3VarQ.l2();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceUI", "can not found contact for user::" + this.f148127h + "", null);
                strL2 = "";
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
            this.f148133l1 = true;
        } else {
            this.f148133l1 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "doSceneGenRemittance, channel: %s", Integer.valueOf(intExtra));
        if ((this.f148124f2 == 4) == true) {
            boolean zC0 = com.tencent.mm.sdk.platformtools.x8.C0(Double.valueOf(this.f148126g2), Double.valueOf(this.f148123f));
            boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(this.f148128h2, str);
            boolean zD02 = com.tencent.mm.sdk.platformtools.x8.D0(this.f148130i2, str4);
            int i18 = !zC0 ? 1 : 0;
            if (!zD0) {
                i18 |= 2;
            }
            if (!zD02) {
                i18 |= 4;
            }
            i17 = i18;
        } else {
            i17 = 0;
        }
        if (W6() instanceof RemittanceLargeMoneyUI) {
            this.W = "";
        }
        double d16 = this.f148123f;
        String str8 = this.f148127h;
        String str9 = this.M;
        com.tencent.mm.plugin.remittance.model.q0 q0Var = new com.tencent.mm.plugin.remittance.model.q0(d16, "1", str8, str9, this.f148135n, this.f148134m, str, i16, str2, str3, str4, str5, this.f148137p, intExtra, this.U, str6, this.f148125g, strL2, str9, f2fDynamicStartPayEvent, this.W, this.V, this.f148281m2, this.Y, this.f148124f2, this.f148131j2, i17, this.X, str7);
        q0Var.setProcessName("RemittanceProcess");
        boolean z16 = this.mKindaEnable;
        g2 g2Var = f2.f148391a;
        if (z16) {
            if (W6() instanceof RemittanceLargeMoneyUI) {
                g2.b();
                g2Var.d();
            } else {
                showLoading();
            }
            doSceneProgress(q0Var, false);
        } else {
            g2.b();
            doSceneProgress(q0Var, !g2Var.d());
        }
        this.W = "";
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void U6() {
        int i16 = this.f148134m;
        if (i16 == 0 || i16 == 2) {
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.j(this.f148127h, this.X), false);
        }
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void V6(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "doUnionTransferPlaceOrder, userName:%s groupName:%s", this.f148127h, this.X);
        ee4.a aVar = this.f148121e;
        if (aVar != null) {
            aVar.b(3, Integer.valueOf(this.f148135n), Double.valueOf(this.f148123f));
        }
        com.tencent.mm.plugin.remittance.model.o1 o1Var = new com.tencent.mm.plugin.remittance.model.o1(this.f148127h, this.X, this.f148123f, this.Y, str, str2);
        if (this.mKindaEnable) {
            showLoading();
            doSceneProgress(o1Var, false);
        } else {
            doSceneProgress(o1Var);
        }
        this.W = "";
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void g7(MMActivity mMActivity, String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            str = mMActivity.getString(R.string.l0g);
        }
        tw4.e1.F(mMActivity, str, null, false, new m8(this, z16));
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void h7() {
        tw4.u7.makeText(getContext(), R.string.hye, 0).show();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI
    public void o7() {
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "7";
        walletGetBulletinEvent.f181874d = new d8(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "[onCreate]", null);
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("pageHasRestored", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "[onCreate] is restore status\uff1f: %s\uff0cneedFinish\uff1f\uff1a%s", Boolean.valueOf(z16), Boolean.valueOf(((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).Ka(z16, "3", "remittance")));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 1, 1);
        addSceneEndListener(2783);
        addSceneEndListener(4465);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2783);
        removeSceneEndListener(4465);
        hideLoading();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("pageHasRestored", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "[onSaveInstanceState]", null);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.i) {
            com.tencent.mm.plugin.remittance.model.i iVar = (com.tencent.mm.plugin.remittance.model.i) n1Var;
            iVar.R(new j8(this, iVar));
            if (iVar.f200674i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceUI", "net error: %s", iVar);
            }
            return true;
        }
        if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.j)) {
            return super.onSceneEnd(i16, i17, str, n1Var);
        }
        hideLoading();
        com.tencent.mm.plugin.remittance.model.j jVar = (com.tencent.mm.plugin.remittance.model.j) n1Var;
        jVar.R(new l8(this, jVar));
        jVar.M(new k8(this, jVar));
        if (jVar.f200674i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceUI", "union net error: %s", jVar);
            hv hvVar = jVar.f147551r;
            if (hvVar == null || com.tencent.mm.sdk.platformtools.x8.K0(hvVar.f401082i)) {
                this.C1 = getString(R.string.k2x);
            } else {
                this.C1 = jVar.f147551r.f401082i;
            }
            a7();
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean shouldEnsureSoterConnection() {
        return true;
    }

    public final void t7() {
        rg0.j1.i();
        this.N = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_CONFIRM_WORDING_STRING, "");
        rg0.j1.i();
        this.P = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_STRING, "");
        rg0.j1.i();
        this.Q = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_FLAG_INT, 0)).intValue();
    }
}
