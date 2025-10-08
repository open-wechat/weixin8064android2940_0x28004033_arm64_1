package com.tencent.mm.plugin.wallet_core.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;

/* loaded from: classes10.dex */
public class WalletVerifyIdCardUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public TextView f170094e;

    /* renamed from: f, reason: collision with root package name */
    public EditHintPasswdView f170095f;

    /* renamed from: g, reason: collision with root package name */
    public rf4.t f170096g = new rf4.t();

    /* renamed from: h, reason: collision with root package name */
    public boolean f170097h = false;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.wallet_core.model.s0 f170098i = new z9(this);

    public static void L6(WalletVerifyIdCardUI walletVerifyIdCardUI) {
        if (walletVerifyIdCardUI.getNetController() != null) {
            walletVerifyIdCardUI.f170095f.getText();
            rf4.z0 z0Var = new rf4.z0();
            z0Var.f345194b = walletVerifyIdCardUI.getInput().getString("key_pwd1");
            z0Var.f345206n = (PayInfo) walletVerifyIdCardUI.getInput().getParcelable("key_pay_info");
            z0Var.f345203k = 1;
            z0Var.f345205m = walletVerifyIdCardUI.getInput().getString("key_cre_type");
            z0Var.f345204l = walletVerifyIdCardUI.f170095f.getText();
            String string = walletVerifyIdCardUI.getInput().getString("kreq_token");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (string == null) {
                string = "";
            }
            z0Var.f345196d = string;
            int i16 = walletVerifyIdCardUI.getInput().getInt("key_pay_flag", 0);
            if (i16 == 1) {
                z0Var.f345193a = "1";
            } else if (i16 != 2) {
                if (i16 == 3) {
                    if (walletVerifyIdCardUI.getInput().getBoolean("key_is_oversea", false)) {
                        z0Var.f345193a = "6";
                    } else {
                        z0Var.f345193a = "3";
                    }
                }
            } else if (walletVerifyIdCardUI.getInput().getBoolean("key_is_oversea", false)) {
                z0Var.f345193a = "5";
            } else {
                z0Var.f345193a = "2";
            }
            Bankcard bankcard = (Bankcard) walletVerifyIdCardUI.getInput().getParcelable("key_bankcard");
            if (bankcard != null) {
                z0Var.f345197e = bankcard.field_bankcardType;
                z0Var.f345198f = bankcard.field_bindSerial;
                String str = bankcard.field_arrive_type;
                z0Var.f345200h = str != null ? str : "";
            } else {
                String string2 = walletVerifyIdCardUI.getInput().getString("key_bank_type");
                z0Var.f345197e = string2;
                if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    z0Var.f345197e = walletVerifyIdCardUI.getInput().getString("key_bind_card_type", "");
                }
            }
            walletVerifyIdCardUI.getNetController().d(z0Var);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8n;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f170094e = (TextView) findViewById(R.id.f43890pr4);
        this.f170095f = (EditHintPasswdView) findViewById(R.id.f43889pr3);
        String string = getInput().getString("key_true_name");
        String string2 = getInput().getString("key_cre_name");
        String string3 = getInput().getString("key_cre_type");
        this.f170094e.setText(getString(R.string.kmi, string, string2));
        this.f170095f.setEditTextMaxLength(4);
        this.f170095f.setEditTextSize(34.0f);
        this.f170095f.setOnInputValidListener(new x9(this));
        if ("1".equals(string3)) {
            setEditFocusListener(this.f170095f, 1, false);
        } else {
            setEditFocusListener(this.f170095f, 1, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        this.f170096g = new rf4.t(getInput());
        initView();
        getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.aaw)));
        View viewJ = getSupportActionBar().j();
        if (viewJ != null && (viewFindViewById = viewJ.findViewById(R.id.d0v)) != null) {
            viewFindViewById.setBackgroundColor(getResources().getColor(R.color.a9e));
        }
        if (eo.h.c(21)) {
            if (eo.h.c(23)) {
                getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
            } else {
                getWindow().setStatusBarColor(getResources().getColor(R.color.BW_90));
            }
        }
        setMMTitle("");
        setBackBtn(new v9(this), R.raw.actionbar_icon_dark_back);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onPreSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "onPreSceneEnd %s %s", Integer.valueOf(i17), n1Var);
        if ((n1Var instanceof com.tencent.mm.wallet_core.model.t0) && i17 == 0) {
            this.f170097h = true;
            tw4.u7.makeText(this, R.string.f49324ku2, 0).show();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVerifyIdCardUI", "tag it isCertInstalled ok", null);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof com.tencent.mm.wallet_core.model.t0)) {
            return false;
        }
        if (i17 == 0 || !((com.tencent.mm.wallet_core.model.t0) n1Var).f200633f) {
            this.f170095f.a();
            return true;
        }
        tw4.e1.F(getContext(), str, null, false, new y9(this));
        return true;
    }
}
