package ef4;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f221128d;

    public z(c0 c0Var) {
        this.f221128d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumePanel$updateCheckBox$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f221128d;
        CheckBox checkBox = c0Var.f220917k;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("recharge_agreement_link_checkbox");
            throw null;
        }
        if (checkBox.getVisibility() == 0) {
            CheckBox checkBox2 = c0Var.f220917k;
            if (checkBox2 == null) {
                kotlin.jvm.internal.o.o("recharge_agreement_link_checkbox");
                throw null;
            }
            if (checkBox2 == null) {
                kotlin.jvm.internal.o.o("recharge_agreement_link_checkbox");
                throw null;
            }
            checkBox2.setChecked(!checkBox2.isChecked());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumePanel$updateCheckBox$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
