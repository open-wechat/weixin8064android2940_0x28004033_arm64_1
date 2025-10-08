package r13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyReceiveUI f341484d;

    public e(WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI) {
        this.f341484d = wxaLuckyMoneyReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WxaLuckyMoneyReceiveUI.f136378z;
        WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI = this.f341484d;
        wxaLuckyMoneyReceiveUI.M6(4, -1);
        wxaLuckyMoneyReceiveUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
