package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import java.util.HashSet;

@tw4.a(1)
/* loaded from: classes10.dex */
public class WalletLqtSimpleCheckPwdUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public TextView f168065e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f168066f;

    /* renamed from: g, reason: collision with root package name */
    public EditHintPasswdView f168067g;

    /* renamed from: h, reason: collision with root package name */
    public jf4.x f168068h;

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        super.cleanUiData(i16);
        EditHintPasswdView editHintPasswdView = this.f168067g;
        if (editHintPasswdView != null) {
            editHintPasswdView.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168065e = (TextView) findViewById(R.id.pes);
        this.f168066f = (TextView) findViewById(R.id.pen);
        this.f168067g = (EditHintPasswdView) findViewById(R.id.hdh);
        com.tencent.mm.wallet_core.ui.r1.d(this.f168065e);
        hideKeyboardPushDownBtn();
        z95.p.b(this.f168067g);
        this.f168067g.setOnInputValidListener(new c8(this));
        this.f168066f.setText(R.string.f49302kq0);
        setEditFocusListener(this.f168067g, 0, false);
        showTenpayKB();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        overridePendingTransition(R.anim.f34723e0, R.anim.f34724e1);
        setBackBtn(new b8(this));
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof jf4.x)) {
            return false;
        }
        if (i16 != 0 || i17 != 0) {
            EditHintPasswdView editHintPasswdView = this.f168067g;
            if (editHintPasswdView == null) {
                return false;
            }
            editHintPasswdView.a();
            return false;
        }
        String text = this.f168067g.getText();
        Intent intent = new Intent();
        intent.putExtra("lqt_enc_pwd", text);
        setResult(-1, intent);
        finish();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.v.class);
    }
}
