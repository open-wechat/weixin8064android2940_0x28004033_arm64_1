package xk3;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ListView;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class x implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f424535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424536e;

    public x(BankRemitBankcardInputUI bankRemitBankcardInputUI, EditText editText) {
        this.f424536e = bankRemitBankcardInputUI;
        this.f424535d = editText;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        EditText editText = this.f424535d;
        if (editText != null) {
            editText.clearFocus();
        }
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424536e;
        ((InputMethodManager) bankRemitBankcardInputUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        ListView listView = bankRemitBankcardInputUI.f147180q;
        if (listView != null) {
            listView.setVisibility(8);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
