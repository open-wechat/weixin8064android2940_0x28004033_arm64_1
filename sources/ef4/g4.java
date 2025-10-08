package ef4;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h4 f220978d;

    public g4(h4 h4Var) {
        this.f220978d = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("click confirm_button, checkbox.isChecked:");
        h4 h4Var = this.f220978d;
        CheckBox checkBox = h4Var.f220995i;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        sb6.append(checkBox.isChecked());
        vc5.g.c("WeCoinSubscriptionAgreementView", sb6.toString());
        CheckBox checkBox2 = h4Var.f220995i;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        if (checkBox2.isChecked()) {
            h4Var.f220988b.f221008b.invoke(h4Var);
            h4Var.f220989c.o();
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(h4Var.f220987a, R.anim.y);
        View view2 = h4Var.f220994h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("agreement_layout");
            throw null;
        }
        view2.startAnimation(animationLoadAnimation);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscriptionAgreementView$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
