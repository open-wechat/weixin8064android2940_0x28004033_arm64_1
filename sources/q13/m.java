package q13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tenpay.android.wechat.MyKeyboardWindow;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f332277d;

    public m(n nVar) {
        this.f332277d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f332277d;
        View view = nVar.f332282h.f136372u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$16$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$16$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        nVar.f332280f.requestFocus();
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = nVar.f332282h;
        MyKeyboardWindow myKeyboardWindow = wxaLuckyMoneyPrepareUI.f136370s;
        if (myKeyboardWindow != null) {
            myKeyboardWindow.setInputEditText(nVar.f332279e);
        }
        wxaLuckyMoneyPrepareUI.f136370s.setXMode(nVar.f332281g);
    }
}
