package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import pb0.a3;
import rf4.b1;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletResetInfoUI extends WalletBaseUI implements z95.i0 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f168571s = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f168572e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f168573f;

    /* renamed from: g, reason: collision with root package name */
    public WalletFormView f168574g;

    /* renamed from: h, reason: collision with root package name */
    public WalletFormView f168575h;

    /* renamed from: i, reason: collision with root package name */
    public WalletFormView f168576i;

    /* renamed from: m, reason: collision with root package name */
    public WalletPhoneInputView f168577m;

    /* renamed from: n, reason: collision with root package name */
    public Orders f168578n;

    /* renamed from: o, reason: collision with root package name */
    public Authen f168579o;

    /* renamed from: p, reason: collision with root package name */
    public ElementQuery f168580p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f168581q;

    /* renamed from: r, reason: collision with root package name */
    public Bankcard f168582r;

    public final boolean L6() {
        boolean zC = this.f168574g.c(null);
        if (this.f168577m.getVisibility() == 0) {
            if ((this.f168577m.f170687h == 0) && !this.f168576i.c(null)) {
                zC = false;
            }
        }
        if (!this.f168575h.c(null)) {
            zC = false;
        }
        if (this.f168578n == null || this.f168579o == null) {
            zC = false;
        }
        if (zC) {
            this.f168572e.setEnabled(true);
            this.f168572e.setClickable(true);
        } else {
            this.f168572e.setEnabled(false);
            this.f168572e.setClickable(false);
        }
        return zC;
    }

    public final void M6() {
        int i16 = getInput().getInt("key_err_code", 408);
        if (i16 == 402) {
            setMMTitle(R.string.kya);
            this.f168575h.setVisibility(0);
            this.f168581q.setText(R.string.ky_);
        } else if (i16 != 403) {
            if (getInput().getBoolean("key_balance_change_phone_need_confirm_phone", true)) {
                setMMTitle(R.string.kye);
                this.f168577m.setVisibility(0);
            } else {
                setMMTitle(R.string.kyc);
            }
            if (this.f168582r != null) {
                this.f168581q.setText(String.format(getString(R.string.kyd), this.f168582r.field_bankPhone));
            }
            if (this.f168580p == null && this.f168582r != null) {
                this.f168580p = ((a3) n0.c(a3.class)).f326223d.a(this.f168582r.field_bankcardType);
            }
            ElementQuery elementQuery = this.f168580p;
            if (elementQuery != null && elementQuery.f169620i) {
                this.f168575h.setVisibility(0);
            }
            ElementQuery elementQuery2 = this.f168580p;
            if (elementQuery2 != null && elementQuery2.f169621m) {
                this.f168574g.setVisibility(0);
            }
        } else {
            setMMTitle(R.string.kyg);
            this.f168574g.setVisibility(0);
            this.f168581q.setText(R.string.kyf);
        }
        Button button = (Button) findViewById(R.id.kao);
        this.f168572e = button;
        button.setOnClickListener(new h0(this));
        L6();
        if (getInput().getInt("key_err_code", 408) == 408 && this.f168580p == null) {
            setContentViewVisibility(4);
        } else {
            setContentViewVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d86;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168581q = (TextView) findViewById(R.id.pex);
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_switch_phone_reset_bank_card");
        if (bankcard == null) {
            bankcard = (Bankcard) getInput().getParcelable("key_bankcard");
        }
        this.f168582r = bankcard;
        this.f168578n = (Orders) getInput().getParcelable("key_orders");
        Authen authen = (Authen) getInput().getParcelable("key_authen");
        this.f168579o = authen;
        if (authen == null) {
            m2.s("Micromsg.WalletResetInfoUI", "authen is null!", null);
            return;
        }
        if (TextUtils.isEmpty(getInput().getString("key_pwd1", ""))) {
            getInput().putString("key_pwd1", this.f168579o.f169525f);
            m2.e("Micromsg.WalletResetInfoUI", "pwd is empty, reset it to input", null);
        }
        this.f168580p = (ElementQuery) getInput().getParcelable("elemt_query");
        WalletPhoneInputView walletPhoneInputView = (WalletPhoneInputView) findViewById(R.id.jn7);
        this.f168577m = walletPhoneInputView;
        this.f168576i = walletPhoneInputView.getPhoneNumberEt();
        boolean z16 = false;
        if (this.f168582r.f169546c3 == 1) {
            this.f168577m.c();
        } else {
            WalletPhoneInputView walletPhoneInputView2 = this.f168577m;
            walletPhoneInputView2.f170687h = 0;
            cv0.a aVar = (cv0.a) ((HashMap) walletPhoneInputView2.f170688i).get("86");
            walletPhoneInputView2.f170690n = aVar.f206379b;
            String str = aVar.f206380c;
            walletPhoneInputView2.f170689m = str;
            walletPhoneInputView2.f170683d.setText(str);
            walletPhoneInputView2.f170685f.setText(walletPhoneInputView2.f170690n);
            walletPhoneInputView2.f170683d.setVisibility(8);
            walletPhoneInputView2.f170685f.setVisibility(8);
            walletPhoneInputView2.f170686g.setVisibility(8);
        }
        EditText editText = (EditText) this.f168577m.findViewById(R.id.f42698l30);
        setEditFocusListener(this.f168577m.getPhoneNumberEt(), 0, false);
        setEditFocusListener(this.f168577m.getPhoneNumberEt(), editText, 0, false, false, true);
        this.f168573f = (WalletFormView) findViewById(R.id.aec);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.cqm);
        this.f168574g = walletFormView;
        z95.p.d(this, walletFormView);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.cpz);
        this.f168575h = walletFormView2;
        z95.p.c(this, walletFormView2);
        this.f168574g.setOnInputValidChangeListener(this);
        this.f168575h.setOnInputValidChangeListener(this);
        this.f168576i.setOnInputValidChangeListener(this);
        MMScrollView mMScrollView = (MMScrollView) findViewById(R.id.f43808pf3);
        mMScrollView.a(mMScrollView, mMScrollView);
        Bankcard bankcard2 = this.f168582r;
        if (bankcard2 != null) {
            this.f168573f.setText(bankcard2.field_desc);
        } else {
            this.f168573f.setVisibility(8);
        }
        M6();
        if (getInput().getInt("key_err_code", 408) == 408 && this.f168580p == null) {
            z16 = true;
        }
        if (z16) {
            doSceneProgress(new jf4.z("", "", null), true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (this.f168577m.d(i16, i17, intent)) {
            return;
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            Bundle input = getInput();
            if ((n1Var instanceof re4.b) || (n1Var instanceof re4.c)) {
                re4.b bVar = (re4.b) n1Var;
                input.putBoolean("key_need_verify_sms", !bVar.f344672z);
                input.putString("kreq_token", bVar.C);
                if (bVar.isPaySuccess) {
                    input.putParcelable("key_orders", bVar.A);
                }
                RealnameGuideHelper realnameGuideHelper = bVar.f200704s;
                if (realnameGuideHelper != null) {
                    input.putParcelable("key_realname_guide_helper", realnameGuideHelper);
                }
                input.putInt("key_err_code", 0);
                com.tencent.mm.wallet_core.a.d(this, input);
                return true;
            }
            if ((n1Var instanceof jf4.z) && this.f168582r != null) {
                b1 b1Var = ((a3) n0.c(a3.class)).f326223d;
                String str2 = this.f168582r.field_bindSerial;
                b1Var.getClass();
                ElementQuery elementQuery = null;
                if (!x8.K0(str2)) {
                    List list = b1Var.f344982b;
                    if (list != null && list.size() != 0) {
                        Iterator it = b1Var.f344982b.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                m2.s("MicroMsg.WalletBankElementManager", "hy: not found given element query", null);
                                break;
                            }
                            ElementQuery elementQuery2 = (ElementQuery) it.next();
                            if (str2.equals(elementQuery2.f169615d)) {
                                elementQuery = elementQuery2;
                                break;
                            }
                        }
                    } else {
                        m2.s("MicroMsg.WalletBankElementManager", "hy: element list is null. get element failed", null);
                    }
                } else {
                    m2.s("MicroMsg.WalletBankElementManager", "hy: bindSerail given is null", null);
                }
                this.f168580p = elementQuery;
                M6();
            }
        }
        return false;
    }
}
