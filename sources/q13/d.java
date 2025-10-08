package q13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyCompleteUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyCompleteUI f332253d;

    public d(WxaLuckyMoneyCompleteUI wxaLuckyMoneyCompleteUI) {
        this.f332253d = wxaLuckyMoneyCompleteUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyCompleteUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxaLuckyMoneyCompleteUI wxaLuckyMoneyCompleteUI = this.f332253d;
        wxaLuckyMoneyCompleteUI.setResult(0, null);
        wxaLuckyMoneyCompleteUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyCompleteUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
