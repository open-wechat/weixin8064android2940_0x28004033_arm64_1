package com.tencent.mm.plugin.wxcredit.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import lm4.y;
import pb0.a3;
import rf4.x1;
import rg0.j1;
import tw4.a;

@a(19)
/* loaded from: classes10.dex */
public class WalletWXCreditOpenResultUI extends WalletBaseUI {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f178336f = 0;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f178337e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8v;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.l2o);
        TextView textView = (TextView) findViewById(R.id.pfn);
        this.f178337e = (CheckBox) findViewById(R.id.a6h);
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_bankcard");
        if (bankcard != null) {
            this.f178337e.setText(getString(R.string.l2q, bankcard.field_bankName));
            textView.setText(R.string.l2r);
        }
        ((Button) findViewById(R.id.kao)).setOnClickListener(new y(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.i();
        j1.u().d().w(196658, Boolean.TRUE);
        x1 x1VarMa = ((a3) n0.c(a3.class)).Ma();
        x1VarMa.getClass();
        x1VarMa.f345177o = x8.i1();
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        getNetController().d(Boolean.valueOf(this.f178337e.isChecked()));
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
