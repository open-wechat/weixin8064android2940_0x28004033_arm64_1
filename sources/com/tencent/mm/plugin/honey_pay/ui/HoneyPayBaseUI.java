package com.tencent.mm.plugin.honey_pay.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import ey2.a;

/* loaded from: classes4.dex */
public abstract class HoneyPayBaseUI extends WalletBaseUI {

    /* renamed from: e */
    public final String f133794e = "MicroMsg.".concat(getClass().getSimpleName());

    /* renamed from: f */
    public int f133795f = R.color.aaw;

    public void L6() {
        setActionbarColor(getResources().getColor(this.f133795f));
        hideActionbarLine();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        L6();
        setBackBtn(new a(this));
    }
}
