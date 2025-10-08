package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import wq4.us6;

/* loaded from: classes10.dex */
public class RemittanceHKUI extends RemittanceBaseUI {
    public static final /* synthetic */ int H1 = 0;
    public int D1;
    public String E1;
    public String F1;
    public String G1;

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void O6() {
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void P6() {
        doSceneProgress(new com.tencent.mm.plugin.remittance.model.y(this.f147815g, this.f147825q, this.D1, ((long) this.f147814f) * 100, this.f147821o == 33 ? 1 : 0), false);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void Q6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent) {
        doSceneProgress(new com.tencent.mm.plugin.remittance.model.z(Math.round(this.f147814f * 100.0d), this.f147815g, this.f147817i, this.N, this.I, this.f147825q, this.D1, this.f147821o == 33 ? 1 : 0), true);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void U6() {
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void W6() {
        tw4.u7.makeText(getContext(), getString(R.string.i0p, this.E1), 0).show();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void b7() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.F1)) {
            return;
        }
        TextView textView = (TextView) findViewById(R.id.af7);
        textView.setText(this.F1);
        textView.setOnClickListener(new t6(this));
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        if (i16 == 4 && i17 == -1) {
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        addSceneEndListener(1529);
        addSceneEndListener(1257);
        this.D1 = getIntent().getIntExtra("hk_currency", 0);
        this.E1 = getIntent().getStringExtra("hk_currencyuint");
        this.F1 = getIntent().getStringExtra("hk_notice");
        this.G1 = getIntent().getStringExtra("hk_notice_url");
        this.f147829s.setTitleText(this.E1);
        this.B.setText(this.E1);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1529);
        removeSceneEndListener(1257);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, w95.f
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.z)) {
            super.onSceneEnd(i16, i17, str, n1Var, z16);
            return;
        }
        com.tencent.mm.plugin.remittance.model.z zVar = (com.tencent.mm.plugin.remittance.model.z) n1Var;
        if (i16 != 0 || i17 != 0) {
            tw4.e1.E(getContext(), str, "", false);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(zVar.f147749f)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceHKUI", "empty payurl", null);
            return;
        }
        us6 us6VarFa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).fa(zVar.f147749f);
        if (us6VarFa == null || com.tencent.mm.sdk.platformtools.x8.K0(us6VarFa.f411931d)) {
            com.tencent.mm.wallet_core.ui.r1.Z(getContext(), zVar.f147749f, false, 4);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceHKUI", "start hk native cashier", null);
        Bundle bundle = new Bundle();
        bundle.putString("attach", us6VarFa.f411931d);
        bundle.putInt("cashierType", us6VarFa.f411934g);
        ((mq4.p) bv4.n0.c(mq4.p.class)).handleHKNativeCashier(getContext(), bundle, new mq4.j() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceHKUI$$a
            @Override // mq4.j
            public final void a(int i18) {
                final RemittanceHKUI remittanceHKUI = this.f148112a;
                int i19 = RemittanceHKUI.H1;
                remittanceHKUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceHKUI", "hkcashier callback, retcode is %s", Integer.valueOf(i18));
                if (i18 == 1) {
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceHKUI$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i26 = RemittanceHKUI.H1;
                            remittanceHKUI.finish();
                        }
                    };
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(runnable, 200L, false);
                }
            }
        });
    }
}
