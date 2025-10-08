package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;

/* loaded from: classes13.dex */
public class LoginSmsUI extends LoginHistoryUI {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f69110x0 = 0;

    /* renamed from: p0, reason: collision with root package name */
    public final yy0.c1 f69111p0 = new yy0.c1();

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI
    public void P6() {
        super.P6();
        if (isFinishing() || getWindow() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("LoginSmsUI", "LoginHistoryUI is finishing", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69085y)) {
            return;
        }
        this.f69081u.f69912b = this.f69085y;
        hideVKB();
        this.f69111p0.a(this, new c6(this));
    }

    public final void X6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        qu0.g gVar = new qu0.g(str, 13, "", 0, "");
        rg0.j1.d().g(gVar);
        this.f69079s = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new b6(this, gVar));
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 32044) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (i17 == -1 && bundleExtra != null && bundleExtra.getString("go_next", "").equals("auth_again")) {
                X6(this.f69085y);
            }
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.T = 3;
        if (!com.tencent.mm.sdk.platformtools.x8.Q0(this.C).booleanValue() && com.tencent.mm.sdk.platformtools.x8.Q0(this.f69085y).booleanValue()) {
            this.f69068e.setText(Q6(this.f69085y));
        }
        this.M.setVisibility(0);
        this.M.setInputType(3);
        this.M.setSendSmsBtnClickListener(new y5(this));
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = this.M;
        z5 z5Var = new z5(this);
        MMClearEditText mMClearEditText = mMFormVerifyCodeInputView.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.addTextChangedListener(z5Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMFormVerifyCodeInputView", "watcher : %s, contentET : %s", z5Var, mMClearEditText);
        }
        if (this.M.getText().toString().length() > 0) {
            this.f69070g.setEnabled(true);
        }
        this.f69070g.setVisibility(0);
        this.f69070g.setOnClickListener(new a6(this));
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.M.b();
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(145, this);
        hideVKB();
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(145, this);
    }
}
