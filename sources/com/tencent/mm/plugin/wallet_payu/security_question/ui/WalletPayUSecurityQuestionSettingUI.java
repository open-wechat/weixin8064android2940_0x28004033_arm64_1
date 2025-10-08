package com.tencent.mm.plugin.wallet_payu.security_question.ui;

import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.q5;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import rg4.d;
import rg4.e;
import rg4.f;
import rg4.g;
import rg4.h;
import rg4.i;
import tw4.a;

@a(3)
/* loaded from: classes10.dex */
public class WalletPayUSecurityQuestionSettingUI extends WalletBaseUI {

    /* renamed from: n */
    public static final /* synthetic */ int f171245n = 0;

    /* renamed from: e */
    public WalletPayUSecurityQuestionView f171246e;

    /* renamed from: f */
    public WalletFormView f171247f;

    /* renamed from: g */
    public Button f171248g;

    /* renamed from: h */
    public q5 f171249h;

    /* renamed from: i */
    public String f171250i = "";

    /* renamed from: m */
    public i f171251m;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c96;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q5 q5Var = new q5(this);
        this.f171249h = q5Var;
        q5Var.f197191n = true;
        q5Var.f197192o = R.style.e6;
        q5Var.f197367u = new d(this);
        q5Var.f197368v = new e(this);
        this.f171251m = new i(this);
        this.f171246e = (WalletPayUSecurityQuestionView) findViewById(R.id.ksz);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.ksy);
        this.f171247f = walletFormView;
        if (walletFormView == null) {
            m2.e("MicroMsg.CommonHintViewConfig", "hy: param error", null);
        } else {
            walletFormView.setIsSecretAnswer(true);
        }
        this.f171248g = (Button) findViewById(R.id.ksx);
        this.f171246e.setOnClickListener(new f(this));
        this.f171247f.setOnInputValidChangeListener(new g(this));
        this.f171248g.setOnClickListener(new h(this));
        i.a(this.f171251m);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
