package q13;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f332273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332274e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f332275f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332276g;

    public l(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, boolean z16, int i16, EditText editText) {
        this.f332276g = wxaLuckyMoneyPrepareUI;
        this.f332273d = z16;
        this.f332274e = i16;
        this.f332275f = editText;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332276g;
        boolean zIsShown = wxaLuckyMoneyPrepareUI.f136372u.isShown();
        boolean z16 = this.f332273d;
        if (!zIsShown && !z16) {
            View view2 = wxaLuckyMoneyPrepareUI.f136372u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wxaLuckyMoneyPrepareUI.f136370s.setInputEditText((EditText) view);
            wxaLuckyMoneyPrepareUI.f136370s.setXMode(this.f332274e);
        } else if (z16) {
            View view3 = wxaLuckyMoneyPrepareUI.f136372u;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((InputMethodManager) wxaLuckyMoneyPrepareUI.getContext().getSystemService("input_method")).showSoftInput(this.f332275f, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
