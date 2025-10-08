package vf4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f381409d;

    public d(i iVar) {
        this.f381409d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierBankcardDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f381409d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierBankcardDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
