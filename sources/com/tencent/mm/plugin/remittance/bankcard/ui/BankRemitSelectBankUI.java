package com.tencent.mm.plugin.remittance.bankcard.ui;

import android.os.Bundle;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dx0.k;
import vk3.g;
import xk3.j1;
import xk3.k1;

/* loaded from: classes4.dex */
public class BankRemitSelectBankUI extends BankRemitBaseUI {

    /* renamed from: f, reason: collision with root package name */
    public BankRemitSortView f147229f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44289jx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        BankRemitSortView bankRemitSortView = (BankRemitSortView) findViewById(R.id.az7);
        this.f147229f = bankRemitSortView;
        bankRemitSortView.setOnItemClickListener(new j1(this));
    }

    @Override // com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.aet);
        addSceneEndListener(k.CTRL_INDEX);
        initView();
        m2.j("MicroMsg.BankRemitSelectBankUI", "do fetch data", null);
        g gVar = new g();
        gVar.N(this);
        doSceneProgress(gVar);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(k.CTRL_INDEX);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof g)) {
            return false;
        }
        g gVar = (g) n1Var;
        gVar.R(new k1(this, gVar));
        if (gVar.f200675m) {
            m2.e("MicroMsg.BankRemitSelectBankUI", "response error: %s, %s", Integer.valueOf(gVar.f383949s.f407916d), gVar.f383949s.f407917e);
            if (!x8.K0(gVar.f383949s.f407917e)) {
                a.makeText(this, gVar.f383949s.f407917e, 1).show();
            }
        }
        if (!gVar.f200674i) {
            return false;
        }
        m2.e("MicroMsg.BankRemitSelectBankUI", "net error: %s", gVar);
        return false;
    }
}
