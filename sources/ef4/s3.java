package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class s3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f221095d;

    public s3(z3 z3Var) {
        this.f221095d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vc5.g.c("WeCoinSubscribePanel", "click info button");
        z3 z3Var = this.f221095d;
        z3Var.f221150r = true;
        c4 c4Var = new c4(z3Var.f221133a, z3Var.f221134b, new r3(z3Var));
        z3Var.f221135c.p(true);
        c4Var.f220934c.q();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
