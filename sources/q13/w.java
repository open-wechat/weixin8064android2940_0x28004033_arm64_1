package q13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.ui.widget.picker.b0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f332295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332296e;

    public w(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, ArrayList arrayList) {
        this.f332296e = wxaLuckyMoneyPrepareUI;
        this.f332295d = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332296e;
        b0 b0Var = new b0(wxaLuckyMoneyPrepareUI.getContext(), this.f332295d);
        b0Var.i(wxaLuckyMoneyPrepareUI.f136376y);
        b0Var.f198850t = new v(this, b0Var);
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
