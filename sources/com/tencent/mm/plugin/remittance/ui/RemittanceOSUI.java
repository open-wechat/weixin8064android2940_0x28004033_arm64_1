package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.autogen.events.WebViewCloseWindowEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import wq4.us6;

@tw4.a(19)
/* loaded from: classes10.dex */
public class RemittanceOSUI extends RemittanceBaseUI {
    public static final /* synthetic */ int J1 = 0;
    public int D1;
    public String E1;
    public String F1;
    public String G1;
    public boolean H1 = false;
    public final IListener I1 = new IListener<WebViewCloseWindowEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceOSUI.1
        {
            this.__eventId = -704562821;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RemittanceOSUI remittanceOSUI = RemittanceOSUI.this;
            if (!remittanceOSUI.H1) {
                return false;
            }
            remittanceOSUI.finish();
            return false;
        }
    };

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void N6() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13337, 2);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void O6() {
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void Q6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent) {
        String strM = nt0.w1.m();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strM)) {
            strM = nt0.w1.s();
        }
        String str7 = strM;
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f147815g, true);
        com.tencent.mm.plugin.remittance.model.j1 j1Var = new com.tencent.mm.plugin.remittance.model.j1(this.f147814f, str7, this.f147815g, ((int) d3VarN.f61774x2) != 0 ? d3VarN.l2() : this.f147815g, str, this.D1);
        j1Var.setProcessName("RemittanceProcess");
        doSceneProgress(j1Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13337, 1, Double.valueOf(this.f147814f));
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, rt.e0
    public void U(String str) {
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void W6() {
        tw4.u7.makeText(getContext(), getString(R.string.i0p, this.E1), 0).show();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI
    public void b7() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.F1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceOSUI", "no bulletin data", null);
        } else {
            com.tencent.mm.wallet_core.ui.r1.u0(null, (TextView) findViewById(R.id.af7), "", this.F1, this.G1);
        }
    }

    public boolean e7(String str) {
        us6 us6VarFa;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (us6VarFa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).fa(str)) == null || com.tencent.mm.sdk.platformtools.x8.K0(us6VarFa.f411931d)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceOSUI", "start hk native cashier", null);
        Bundle bundle = new Bundle();
        bundle.putString("attach", us6VarFa.f411931d);
        bundle.putInt("cashierType", us6VarFa.f411934g);
        ((mq4.p) bv4.n0.c(mq4.p.class)).handleHKNativeCashier(getContext(), bundle, new mq4.j() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceOSUI$$a
            @Override // mq4.j
            public final void a(int i16) {
                final RemittanceOSUI remittanceOSUI = this.f148244a;
                int i17 = RemittanceOSUI.J1;
                remittanceOSUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceOSUI", "hkcashier callback, retcode is %s", Integer.valueOf(i16));
                if (i16 == 1) {
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceOSUI$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i18 = RemittanceOSUI.J1;
                            remittanceOSUI.finish();
                        }
                    };
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(runnable, 200L, false);
                }
            }
        });
        return true;
    }

    public void f7(String str) {
        if (e7(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        com.tencent.mm.wallet_core.ui.r1.X(getContext(), intent, 3);
        this.H1 = true;
    }

    public void g7(String str) {
        if (e7(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        com.tencent.mm.wallet_core.ui.r1.X(getContext(), intent, 3);
        this.H1 = true;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ce_;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        this.H1 = false;
        if (i16 == 3 && i17 == -1) {
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.I1.alive();
        this.mNetSceneMgr.c(1622);
        this.mNetSceneMgr.c(1574);
        initView();
        this.f147829s.setTitleText("");
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this);
        this.D1 = getIntent().getIntExtra("os_currency", 0);
        this.E1 = getIntent().getStringExtra("os_currencyuint");
        getIntent().getStringExtra("os_currencywording");
        this.F1 = getIntent().getStringExtra("os_notice");
        this.G1 = getIntent().getStringExtra("os_notice_url");
        this.f147829s.setTitleText(this.E1);
        b7();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.I1.dead();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().n(this);
        this.mNetSceneMgr.i(1622);
        this.mNetSceneMgr.i(1574);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, w95.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r13, int r14, java.lang.String r15, com.tencent.mm.modelbase.n1 r16, boolean r17) {
        /*
            r12 = this;
            r7 = r12
            r0 = r16
            super.onSceneEnd(r13, r14, r15, r16, r17)
            if (r13 != 0) goto La5
            if (r14 != 0) goto La5
            boolean r1 = r0 instanceof com.tencent.mm.plugin.remittance.model.j1
            if (r1 == 0) goto La5
            r8 = r0
            com.tencent.mm.plugin.remittance.model.j1 r8 = (com.tencent.mm.plugin.remittance.model.j1) r8
            int r0 = r8.f147558h
            r9 = 0
            if (r0 <= 0) goto L7f
            int r1 = r8.f147559i
            r2 = 2131774093(0x7f104a8d, float:1.9179592E38)
            r3 = 2131774024(0x7f104a48, float:1.9179452E38)
            r4 = 2131756264(0x7f1004e8, float:1.914343E38)
            r5 = 2131774110(0x7f104a9e, float:1.9179627E38)
            r10 = 1
            if (r1 != 0) goto L52
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = r12.getString(r5, r0)
            java.lang.String r4 = r12.getString(r4)
            java.lang.String r3 = r12.getString(r3)
            java.lang.String r5 = r12.getString(r2)
            com.tencent.mm.plugin.remittance.ui.a7 r6 = new com.tencent.mm.plugin.remittance.ui.a7
            r6.<init>(r12, r8)
            com.tencent.mm.plugin.remittance.ui.b7 r11 = new com.tencent.mm.plugin.remittance.ui.b7
            r11.<init>(r12, r8)
            r0 = r12
            r2 = r4
            r4 = r5
            r5 = r6
            r6 = r11
            tw4.e1.z(r0, r1, r2, r3, r4, r5, r6)
            goto L80
        L52:
            if (r1 != r10) goto L7f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = r12.getString(r5, r0)
            java.lang.String r4 = r12.getString(r4)
            java.lang.String r3 = r12.getString(r3)
            java.lang.String r5 = r12.getString(r2)
            com.tencent.mm.plugin.remittance.ui.c7 r6 = new com.tencent.mm.plugin.remittance.ui.c7
            r6.<init>(r12, r8)
            com.tencent.mm.plugin.remittance.ui.d7 r11 = new com.tencent.mm.plugin.remittance.ui.d7
            r11.<init>(r12, r8)
            r0 = r12
            r2 = r4
            r4 = r5
            r5 = r6
            r6 = r11
            tw4.e1.z(r0, r1, r2, r3, r4, r5, r6)
            goto L80
        L7f:
            r10 = r9
        L80:
            if (r10 != 0) goto La5
            java.lang.String r0 = r8.f147556f
            boolean r0 = r12.e7(r0)
            if (r0 == 0) goto L8b
            return
        L8b:
            java.lang.String r0 = r8.f147556f
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r2 = "rawUrl"
            r1.putExtra(r2, r0)
            java.lang.String r0 = "showShare"
            r1.putExtra(r0, r9)
            androidx.appcompat.app.AppCompatActivity r0 = r12.getContext()
            r2 = 3
            com.tencent.mm.wallet_core.ui.r1.X(r0, r1, r2)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceOSUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1, boolean):void");
    }
}
