package q13;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f332254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f332255e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332256f;

    public e(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, EditText editText, EditText editText2) {
        this.f332256f = wxaLuckyMoneyPrepareUI;
        this.f332254d = editText;
        this.f332255e = editText2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f332254d.setOnClickListener(null);
        this.f332255e.setOnClickListener(null);
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332256f;
        wxaLuckyMoneyPrepareUI.setEditFocusListener(wxaLuckyMoneyPrepareUI.f136366o, 2, false);
        wxaLuckyMoneyPrepareUI.setEditFocusListener(wxaLuckyMoneyPrepareUI.f136365n, 0, false);
        wxaLuckyMoneyPrepareUI.f136370s.setXMode(2);
        wxaLuckyMoneyPrepareUI.f136370s.setInputEditText((EditText) view);
        View view2 = wxaLuckyMoneyPrepareUI.f136372u;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$10", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$10", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
