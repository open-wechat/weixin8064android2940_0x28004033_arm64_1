package ef4;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f221110d;

    public v3(z3 z3Var) {
        this.f221110d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vc5.g.c("WeCoinSubscribePanel", "click agreement");
        CheckBox checkBox = this.f221110d.f221145m;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
