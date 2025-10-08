package ef4;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class e4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h4 f220965d;

    public e4(h4 h4Var) {
        this.f220965d = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vc5.g.c("WeCoinSubscriptionAgreementView", "click agreement");
        CheckBox checkBox = this.f220965d.f220995i;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
