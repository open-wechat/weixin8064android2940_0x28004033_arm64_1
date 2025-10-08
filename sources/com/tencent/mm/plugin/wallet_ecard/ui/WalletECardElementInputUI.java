package com.tencent.mm.plugin.wallet_ecard.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class WalletECardElementInputUI extends WalletECardBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f170986e;

    /* renamed from: f, reason: collision with root package name */
    public ElementQuery f170987f;

    public final void L6() {
        if (this.f170987f == null) {
            this.f170987f = new ElementQuery();
        }
        if (x8.K0(this.f170987f.f169616e)) {
            this.f170986e.setText("");
            return;
        }
        if (!x8.K0(this.f170987f.f169628t)) {
            this.f170986e.setText(this.f170987f.f169616e + " " + this.f170987f.f169628t);
            return;
        }
        if (2 == this.f170987f.f169626r) {
            this.f170986e.setText(this.f170987f.f169616e + " " + getString(R.string.kki));
            return;
        }
        this.f170986e.setText(this.f170987f.f169616e + " " + getString(R.string.kl8));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4y;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.pbk);
        this.f170986e = walletFormView;
        walletFormView.setOnClickListener(new h(this));
        ((Button) findViewById(R.id.kao)).setOnClickListener(new i(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.WalletECardElementInputUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            return;
        }
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
        } else {
            this.f170987f = (ElementQuery) intent.getParcelableExtra("elemt_query");
            L6();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.bt9);
        initView();
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
