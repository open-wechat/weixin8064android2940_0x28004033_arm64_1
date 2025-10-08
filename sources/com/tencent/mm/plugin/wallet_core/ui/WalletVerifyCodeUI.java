package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Objects;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletVerifyCodeUI extends WalletBaseUI implements z95.i0 {

    /* renamed from: g, reason: collision with root package name */
    public Button f170080g;

    /* renamed from: h, reason: collision with root package name */
    public Button f170081h;

    /* renamed from: i, reason: collision with root package name */
    public PayInfo f170082i;

    /* renamed from: m, reason: collision with root package name */
    public String f170083m;

    /* renamed from: n, reason: collision with root package name */
    public Authen f170084n;

    /* renamed from: o, reason: collision with root package name */
    public String f170085o;

    /* renamed from: r, reason: collision with root package name */
    public TextView f170088r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f170089s;

    /* renamed from: e, reason: collision with root package name */
    public final int f170078e = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f170079f = null;

    /* renamed from: p, reason: collision with root package name */
    public boolean f170086p = false;

    /* renamed from: q, reason: collision with root package name */
    public u9 f170087q = null;

    /* renamed from: t, reason: collision with root package name */
    public boolean f170090t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f170091u = true;

    /* renamed from: v, reason: collision with root package name */
    public rf4.t f170092v = new rf4.t();

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.wallet_core.model.s0 f170093w = new t9(this);

    public void L6() {
        Bundle input = getInput();
        String string = getInput().getString("key_pwd1");
        String text = this.f170079f.getText();
        this.f170083m = text;
        rf4.z0 z0Var = new rf4.z0();
        z0Var.f345194b = string;
        z0Var.f345206n = this.f170082i;
        z0Var.f345195c = text;
        String string2 = getInput().getString("kreq_token");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string2 == null) {
            string2 = "";
        }
        z0Var.f345196d = string2;
        Bankcard bankcard = (Bankcard) input.getParcelable("key_bankcard");
        if (bankcard != null) {
            z0Var.f345197e = bankcard.field_bankcardType;
            z0Var.f345198f = bankcard.field_bindSerial;
            String str = bankcard.field_arrive_type;
            z0Var.f345200h = str != null ? str : "";
        } else {
            String string3 = getInput().getString("key_bank_type");
            z0Var.f345197e = string3;
            if (com.tencent.mm.sdk.platformtools.x8.K0(string3)) {
                z0Var.f345197e = getInput().getString("key_bind_card_type", "");
            }
        }
        String string4 = input.getString("key_bind_card_user_token", null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
            z0Var.f345207o = 1;
            z0Var.f345208p = string4;
        }
        Objects.toString(z0Var.f345206n);
        input.putString("key_verify_code", this.f170083m);
        com.tencent.mm.wallet_core.a.g(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "do verify result : " + getNetController().d(this.f170083m, z0Var), null);
    }

    public String M6() {
        Bankcard bankcard;
        String string = getInput().getString("key_mobile");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string == null) {
            string = "";
        }
        return (!com.tencent.mm.sdk.platformtools.x8.K0(string) || (bankcard = (Bankcard) getInput().getParcelable("key_bankcard")) == null) ? string : bankcard.field_mobile;
    }

    public void N6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "get verify code!", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        PayInfo payInfo = this.f170082i;
        objArr[0] = Integer.valueOf((payInfo == null || payInfo.f181649e == 0) ? 2 : 1);
        objArr[1] = Integer.valueOf(this.f170086p ? 2 : 1);
        g0Var.c(10706, objArr);
        this.f170086p = true;
        this.f170080g.setClickable(false);
        this.f170080g.setEnabled(false);
        u9 u9Var = this.f170087q;
        if (u9Var != null) {
            u9Var.cancel();
            this.f170087q = null;
        }
        u9 u9Var2 = new u9(this, this.f170078e, 1000L);
        this.f170087q = u9Var2;
        u9Var2.start();
        if (getNetController().f(this.f170083m) || resend(false)) {
            return;
        }
        Authen authen = (Authen) getInput().getParcelable("key_authen");
        this.f170084n = authen;
        if (authen == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletVertifyCodeUI", "error authen is null", null);
        } else {
            com.tencent.mm.plugin.wallet_core.utils.a1.e();
        }
    }

    public final void O6() {
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_bankcard");
        String strM6 = M6();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strM6) && bankcard != null) {
            strM6 = bankcard.field_mobile;
            getInput().putString("key_mobile", strM6);
        }
        this.f170089s.setText(getString(R.string.kxb, strM6));
        CharSequence tips = getTips(0);
        if (com.tencent.mm.sdk.platformtools.x8.J0(tips)) {
            this.f170088r.setText(String.format(getString(R.string.l0m), strM6));
        } else {
            this.f170088r.setText(tips);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "do finish: %s", new com.tencent.mm.sdk.platformtools.c4());
        super.finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean getCancelable() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8l;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletVerifyCodeUI.initView():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        boolean booleanExtra = getIntent().getBooleanExtra("key_need_confirm_finish", false);
        PayInfo payInfo = this.f170082i;
        if ((payInfo == null || !payInfo.f181652h) && !booleanExtra) {
            return super.needConfirmFinish();
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "on create", null);
        setMMTitle(R.string.f49359l11);
        this.f170082i = (PayInfo) getInput().getParcelable("key_pay_info");
        this.f170085o = getInput().getString("key_bank_phone");
        this.f170092v = new rf4.t(getInput());
        boolean z16 = false;
        this.f170086p = false;
        initView();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        PayInfo payInfo = this.f170082i;
        objArr[0] = Integer.valueOf((payInfo == null || payInfo.f181649e == 0) ? 2 : 1);
        objArr[1] = Integer.valueOf(this.f170086p ? 2 : 1);
        g0Var.c(10706, objArr);
        com.tencent.mm.plugin.wallet_core.utils.a1.e();
        com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 4);
        rf4.t tVar = this.f170092v;
        if (tVar.f345134b != 0 && !com.tencent.mm.sdk.platformtools.x8.K0(tVar.f345135c)) {
            z16 = true;
        }
        if (z16) {
            g0Var.c(13731, 5);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f170092v.f345137e.f200591a)) {
                setMMTitle(this.f170092v.f345137e.f200591a);
            }
            TextView textView = this.f170088r;
            if (textView != null) {
                textView.setText(getString(R.string.l0t));
            }
            if (this.f170081h != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f170092v.f345137e.f200592b)) {
                this.f170081h.setText(this.f170092v.f345137e.f200592b);
            }
        }
        this.mNetSceneMgr.c(1580);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.mNetSceneMgr.i(1580);
        super.onDestroy();
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        if (this.f170079f.c(null)) {
            this.f170081h.setEnabled(true);
            this.f170081h.setClickable(true);
        } else {
            this.f170081h.setEnabled(false);
            this.f170081h.setClickable(false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        O6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onPreSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "onPreSceneEnd %s %s", Integer.valueOf(i17), n1Var);
        if ((n1Var instanceof com.tencent.mm.wallet_core.model.t0) && i17 == 0) {
            this.f170090t = true;
            tw4.u7.makeText(this, R.string.f49324ku2, 0).show();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "tag it isCertInstalled ok", null);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.tencent.mm.wallet_core.model.t0
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1c
            if (r11 == 0) goto L1b
            com.tencent.mm.wallet_core.model.t0 r13 = (com.tencent.mm.wallet_core.model.t0) r13
            boolean r10 = r13.f200633f
            if (r10 == 0) goto L1b
            androidx.appcompat.app.AppCompatActivity r10 = r9.getContext()
            com.tencent.mm.plugin.wallet_core.ui.i9 r11 = new com.tencent.mm.plugin.wallet_core.ui.i9
            r11.<init>(r9)
            tw4.e1.F(r10, r12, r3, r1, r11)
        L1b:
            return r2
        L1c:
            if (r10 != 0) goto Ld4
            if (r11 != 0) goto Ld4
            com.tencent.mm.wallet_core.h r10 = com.tencent.mm.wallet_core.a.g(r9)
            boolean r11 = r13 instanceof jf4.e0
            java.lang.String r12 = "MicroMsg.WalletVertifyCodeUI"
            if (r11 == 0) goto L51
            android.os.Bundle r11 = r9.getInput()
            java.lang.String r0 = "intent_bind_end"
            r11.putBoolean(r0, r2)
            if (r10 == 0) goto L4b
            java.lang.String r11 = "realname_verify_process"
            java.lang.String r0 = r10.e()
            boolean r11 = r11.equals(r0)
            if (r11 != 0) goto L4b
            r11 = 2131779263(0x7f105ebf, float:1.9190078E38)
            java.lang.String r11 = r9.getString(r11)
            tw4.e1.S(r9, r11)
        L4b:
            java.lang.String r11 = "query bound bank card resp!"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r11, r3)
            goto L6d
        L51:
            boolean r11 = r10.t(r9, r3)
            if (r11 == 0) goto L6d
            jf4.e0 r11 = new jf4.e0
            java.lang.String r0 = r9.getPayReqKey()
            r4 = 13
            r11.<init>(r0, r4)
            r9.doSceneForceProgress(r11)
            java.lang.String r11 = "to query bound bank card!"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r11, r3)
            r11 = r1
            goto L6e
        L6d:
            r11 = r2
        L6e:
            boolean r0 = r13 instanceof jf4.w
            if (r0 == 0) goto L91
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = com.tencent.mm.plugin.wallet_core.utils.a1.f170813a
            long r5 = r5 - r7
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r7
            int r5 = (int) r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            r5 = 10707(0x29d3, float:1.5004E-41)
            r0.c(r5, r4)
        L91:
            com.tencent.mm.plugin.wallet_core.model.Authen r0 = r9.f170084n
            if (r0 == 0) goto Lae
            boolean r0 = r13 instanceof com.tencent.mm.wallet_core.tenpay.model.o
            if (r0 == 0) goto Lae
            com.tencent.mm.wallet_core.tenpay.model.o r13 = (com.tencent.mm.wallet_core.tenpay.model.o) r13
            java.lang.String r13 = r13.getToken()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r13)
            if (r0 != 0) goto Lae
            android.os.Bundle r0 = r9.getInput()
            java.lang.String r4 = "kreq_token"
            r0.putString(r4, r13)
        Lae:
            if (r11 == 0) goto Ld4
            java.lang.String r11 = "forwardProcess1 and finish!"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r11, r3)
            android.os.Bundle r11 = r9.getInput()
            com.tencent.mm.wallet_core.a.d(r9, r11)
            if (r10 == 0) goto Lcb
            java.lang.String r10 = r10.e()
            java.lang.String r11 = "PayProcess"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto Lcb
            goto Ld3
        Lcb:
            java.lang.String r10 = "finish self"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r10, r3)
            r9.finish()
        Ld3:
            return r2
        Ld4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletVerifyCodeUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }
}
