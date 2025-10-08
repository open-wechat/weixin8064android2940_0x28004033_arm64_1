package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.o3;
import java.util.ArrayList;
import java.util.Collections;
import pb0.a3;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletChangeLoanRepayBankcardUI extends WalletChangeBankcardUI {
    public String B;

    @Override // com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI
    public o3 N6() {
        ArrayList arrayList = ((a3) bv4.n0.c(a3.class)).Ia().f345144a;
        this.f168637i = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, new f(this));
        }
        o3 o3Var = new o3(this, this.f168637i, this.f168639n, this.f168643r);
        o3Var.f170520h = this.B;
        return o3Var;
    }

    @Override // com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI
    public void P6(int i16) {
        ArrayList arrayList = this.f168637i;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = this.f168637i;
        if (arrayList2 != null && i16 < size) {
            Bankcard bankcard = (Bankcard) arrayList2.get(i16);
            this.f168640o = bankcard;
            this.f168641p.f170520h = bankcard.field_bindSerial;
            this.f168635g.setEnabled(true);
            this.f168641p.notifyDataSetChanged();
            Intent intent = new Intent();
            intent.putExtra("bindSerial", bankcard.field_bindSerial);
            intent.putExtra("ret", 0);
            setResult(-1, intent);
        } else if (size == i16) {
            Intent intent2 = new Intent();
            intent2.putExtra("ret", TXLivePluginDef.ErrorCode.CODE_PLATFORMVIEWNOTFOUND);
            setResult(-1, intent2);
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI, com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.B = getIntent().getStringExtra("bindSerial");
        super.onCreate(bundle);
        setBackBtn(new m(this));
    }
}
