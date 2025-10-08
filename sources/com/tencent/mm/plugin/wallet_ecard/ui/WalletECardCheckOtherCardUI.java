package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import z95.i0;
import z95.p;

/* loaded from: classes10.dex */
public class WalletECardCheckOtherCardUI extends WalletECardBaseUI implements i0 {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f170982e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f170983f;

    /* renamed from: g, reason: collision with root package name */
    public Button f170984g;

    /* renamed from: h, reason: collision with root package name */
    public String f170985h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4x;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f170982e = (WalletFormView) findViewById(R.id.bsr);
        this.f170983f = (WalletFormView) findViewById(R.id.bss);
        this.f170984g = (Button) findViewById(R.id.bst);
        p.a(this.f170982e);
        p.f(this, this.f170983f);
        if (x8.K0(this.f170985h)) {
            this.f170982e.setHint(getString(R.string.bt6));
        } else {
            this.f170982e.setHint(getString(R.string.bt5, this.f170985h));
        }
        this.f170983f.setHint(getString(R.string.bt7));
        this.f170982e.setOnInputValidChangeListener(this);
        this.f170983f.setOnInputValidChangeListener(this);
        setEditFocusListener(this.f170982e, 0, false);
        setEditFocusListener(this.f170983f, 0, false);
        this.f170984g.setEnabled(false);
        this.f170984g.setClickable(false);
        this.f170984g.setOnClickListener(new g(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f170985h = getInput().getString("key_true_name", "");
        setMMTitle(getString(R.string.bt8));
        this.mNetSceneMgr.c(385);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mNetSceneMgr.i(385);
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        if (this.f170982e.n() && this.f170983f.n()) {
            this.f170984g.setEnabled(true);
            this.f170984g.setClickable(true);
        } else {
            this.f170984g.setEnabled(false);
            this.f170984g.setClickable(false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
