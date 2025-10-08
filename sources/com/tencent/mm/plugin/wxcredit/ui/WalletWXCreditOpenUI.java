package com.tencent.mm.plugin.wxcredit.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import lm4.a0;
import lm4.b0;
import lm4.z;

/* loaded from: classes10.dex */
public class WalletWXCreditOpenUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Button f178338e;

    /* renamed from: f, reason: collision with root package name */
    public Bankcard f178339f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8w;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.l2u);
        ((CheckBox) findViewById(R.id.f39522nu)).setOnCheckedChangeListener(new z(this));
        findViewById(R.id.f39515nn).setOnClickListener(new a0(this));
        Button button = (Button) findViewById(R.id.kao);
        this.f178338e = button;
        button.setOnClickListener(new b0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f178339f = (Bankcard) getInput().getParcelable("key_bankcard");
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
