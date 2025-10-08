package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h4 f220971d;

    public f4(h4 h4Var) {
        this.f220971d = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h4 h4Var = this.f220971d;
        h4Var.f220988b.f221009c.invoke(h4Var);
        h4Var.f220989c.o();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
