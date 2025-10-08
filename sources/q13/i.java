package q13;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f332266d;

    /* renamed from: e */
    public final /* synthetic */ k f332267e;

    public i(k kVar, View view) {
        this.f332267e = kVar;
        this.f332266d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f332267e;
        boolean zIsShown = kVar.f332272g.f136372u.isShown();
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = kVar.f332272g;
        View view = this.f332266d;
        if (!zIsShown && view.isShown()) {
            View view2 = wxaLuckyMoneyPrepareUI.f136372u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$14$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$14$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        wxaLuckyMoneyPrepareUI.f136370s.setXMode(kVar.f332270e);
        wxaLuckyMoneyPrepareUI.f136370s.setInputEditText((EditText) view);
        ((InputMethodManager) wxaLuckyMoneyPrepareUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
