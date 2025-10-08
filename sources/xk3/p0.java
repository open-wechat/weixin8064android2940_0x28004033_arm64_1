package xk3;

import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitDetailUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class p0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitDetailUI f424504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(BankRemitDetailUI bankRemitDetailUI) {
        super(false);
        this.f424504d = bankRemitDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.BankRemitDetailUI", "click finish btn", null);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.ui.LauncherUI"));
        intent.addFlags(67108864);
        BankRemitDetailUI bankRemitDetailUI = this.f424504d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(bankRemitDetailUI, arrayList.toArray(), "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitDetailUI$2", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        bankRemitDetailUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(bankRemitDetailUI, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitDetailUI$2", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
