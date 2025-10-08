package com.tencent.mm.plugin.wallet_payu.bind.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardDetailUI;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes10.dex */
public class WalletPayUBankcardDetailUI extends WalletBankcardDetailUI {
    @Override // com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardDetailUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (1 == this.f168523e.field_bankcardState) {
            N6();
            View viewFindViewById = findViewById(R.id.pa_);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUBankcardDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUBankcardDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.pa9);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUBankcardDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUBankcardDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            M6(false);
        }
        View viewFindViewById3 = findViewById(R.id.pab);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUBankcardDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/wallet_payu/bind/ui/WalletPayUBankcardDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) findViewById(R.id.pad)).setText(R.string.f49239kg3);
    }
}
