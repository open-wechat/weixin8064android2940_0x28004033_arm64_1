package q13;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tenpay.android.wechat.MyKeyboardWindow;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f332278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f332279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f332280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f332281g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332282h;

    public n(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, boolean z16, EditText editText, View view, int i16) {
        this.f332282h = wxaLuckyMoneyPrepareUI;
        this.f332278d = z16;
        this.f332279e = editText;
        this.f332280f = view;
        this.f332281g = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332282h;
        boolean zIsShown = wxaLuckyMoneyPrepareUI.f136372u.isShown();
        EditText editText = this.f332279e;
        boolean z16 = this.f332278d;
        if (zIsShown && !z16) {
            MyKeyboardWindow myKeyboardWindow = wxaLuckyMoneyPrepareUI.f136370s;
            if (myKeyboardWindow != null) {
                myKeyboardWindow.setInputEditText(editText);
            }
        } else if (!wxaLuckyMoneyPrepareUI.f136372u.isShown() && !z16) {
            ((InputMethodManager) wxaLuckyMoneyPrepareUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new q3().postDelayed(new m(this), 200L);
        } else if (z16) {
            View view2 = wxaLuckyMoneyPrepareUI.f136372u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$16", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$16", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((InputMethodManager) wxaLuckyMoneyPrepareUI.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
