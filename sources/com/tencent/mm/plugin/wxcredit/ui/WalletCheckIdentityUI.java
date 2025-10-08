package com.tencent.mm.plugin.wxcredit.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import lm4.c;
import z95.n;
import z95.p;

/* loaded from: classes10.dex */
public class WalletCheckIdentityUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f178305e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f178306f;

    /* renamed from: g, reason: collision with root package name */
    public String f178307g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8q;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.kjx);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.k3n);
        this.f178305e = walletFormView;
        p.h(this, walletFormView);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.f41760h83);
        this.f178306f = walletFormView2;
        if (walletFormView2 == null) {
            m2.e("MicroMsg.CommonHintViewConfig", "hy: param error", null);
        } else {
            walletFormView2.setLogicDelegate(new n(1, walletFormView2));
        }
        setEditFocusListener(this.f178306f, 1, false);
        String string = getInput().getString("key_pre_name");
        this.f178307g = getInput().getString("key_pre_indentity");
        if (!x8.K0(string)) {
            this.f178305e.getPrefilledTv().setText(string);
            this.f178305e.setHint(getString(R.string.kjm));
        }
        if (!x8.K0(this.f178307g)) {
            this.f178306f.setMaxInputLength(4);
            this.f178306f.getPrefilledTv().setText(this.f178307g);
            this.f178306f.setHint(getString(R.string.kid));
        }
        findViewById(R.id.kao).setOnClickListener(new c(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
