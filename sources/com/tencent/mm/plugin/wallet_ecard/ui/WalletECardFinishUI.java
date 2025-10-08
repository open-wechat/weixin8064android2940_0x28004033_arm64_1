package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.cq4;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletECardFinishUI extends WalletECardBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Button f170988e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170989f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        cq4 cq4Var;
        this.f170989f = (TextView) findViewById(R.id.cut);
        byte[] byteArray = getInput().getByteArray("key_open_card_finish_title");
        if (byteArray != null) {
            try {
                if (byteArray.length != 0 && (cq4Var = (cq4) new cq4().parseFrom(byteArray)) != null && !x8.K0(cq4Var.f396673e)) {
                    this.f170989f.setText(cq4Var.f396673e);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WalletECardFinishUI", e16, "", new Object[0]);
            }
        }
        Button button = (Button) findViewById(R.id.g68);
        this.f170988e = button;
        button.setOnClickListener(new k(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        enableBackMenu(false);
        setBackBtn(new j(this));
        showHomeBtn(false);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
