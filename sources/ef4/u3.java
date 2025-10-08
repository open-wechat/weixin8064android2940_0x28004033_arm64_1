package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class u3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f221105d;

    public u3(z3 z3Var) {
        this.f221105d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vc5.g.c("WeCoinSubscribePanel", "click right button");
        z3 z3Var = this.f221105d;
        z3Var.f221148p = 1;
        z3Var.a();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
