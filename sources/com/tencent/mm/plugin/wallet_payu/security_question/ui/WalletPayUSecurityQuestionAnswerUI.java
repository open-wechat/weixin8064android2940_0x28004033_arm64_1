package com.tencent.mm.plugin.wallet_payu.security_question.ui;

import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_payu.security_question.model.PayUSecurityQuestion;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import rg4.b;
import rg4.c;
import tw4.a;

@a(3)
/* loaded from: classes10.dex */
public class WalletPayUSecurityQuestionAnswerUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletPayUSecurityQuestionView f171241e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f171242f;

    /* renamed from: g, reason: collision with root package name */
    public Button f171243g;

    /* renamed from: h, reason: collision with root package name */
    public c f171244h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45372c95;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f171244h = new c(this);
        this.f171241e = (WalletPayUSecurityQuestionView) findViewById(R.id.ksz);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.ksy);
        this.f171242f = walletFormView;
        if (walletFormView == null) {
            m2.e("MicroMsg.CommonHintViewConfig", "hy: param error", null);
        } else {
            walletFormView.setIsSecretAnswer(true);
        }
        this.f171243g = (Button) findViewById(R.id.ksx);
        this.f171242f.setOnInputValidChangeListener(new rg4.a(this));
        this.f171243g.setOnClickListener(new b(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        PayUSecurityQuestion payUSecurityQuestion = (PayUSecurityQuestion) getInput().getParcelable("key_security_question");
        if (payUSecurityQuestion != null) {
            this.f171241e.setQuestionText(payUSecurityQuestion.f171240e);
        }
        this.f171242f.d();
        return false;
    }
}
