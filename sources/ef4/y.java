package ef4;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f221121d;

    public y(c0 c0Var) {
        this.f221121d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumePanel$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("WeCoinConsumePanel", "click confirm button", null);
        c0 c0Var = this.f221121d;
        View view2 = c0Var.f220916j;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("recharge_agreement_link_ll");
            throw null;
        }
        if (view2.getVisibility() == 8) {
            c0Var.f220908b.f220948f.invoke(c0Var);
        } else {
            CheckBox checkBox = c0Var.f220917k;
            if (checkBox == null) {
                kotlin.jvm.internal.o.o("recharge_agreement_link_checkbox");
                throw null;
            }
            if (checkBox.isChecked()) {
                c0Var.f220908b.f220948f.invoke(c0Var);
            } else {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(c0Var.f220907a, R.anim.y);
                View view3 = c0Var.f220916j;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("recharge_agreement_link_ll");
                    throw null;
                }
                view3.startAnimation(animationLoadAnimation);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumePanel$bindAction$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
