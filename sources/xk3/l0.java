package xk3;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class l0 extends View.AccessibilityDelegate {
    public l0(BankRemitBankcardInputUI bankRemitBankcardInputUI, i iVar) {
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        BankRemitBankcardInputUI bankRemitBankcardInputUI;
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (accessibilityEvent.getEventType() != 32768 || (bankRemitBankcardInputUI = (BankRemitBankcardInputUI) view.getContext()) == null) {
            return;
        }
        View viewFindViewById = bankRemitBankcardInputUI.findViewById(R.id.k3p);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI$CardNumberTitleAccessibilityDelegate", "onInitializeAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI$CardNumberTitleAccessibilityDelegate", "onInitializeAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WalletFormView walletFormView = bankRemitBankcardInputUI.f147172f;
        if (walletFormView != null) {
            walletFormView.e();
            bankRemitBankcardInputUI.hideVKB();
        }
    }
}
