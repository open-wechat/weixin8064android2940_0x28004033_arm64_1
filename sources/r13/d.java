package r13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyReceiveUI f341483d;

    public d(WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI) {
        this.f341483d = wxaLuckyMoneyReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f341483d.f136381n;
        if (aVar != null) {
            k kVar = (k) aVar;
            if (kVar.f341490a == null) {
                m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onDetailBtnClick ui == null", null);
            } else {
                kVar.b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
