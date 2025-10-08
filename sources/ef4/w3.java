package ef4;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f221115d;

    public w3(z3 z3Var) {
        this.f221115d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("click confirm_button, checkbox.isChecked:");
        z3 z3Var = this.f221115d;
        CheckBox checkBox = z3Var.f221145m;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        sb6.append(checkBox.isChecked());
        vc5.g.c("WeCoinSubscribePanel", sb6.toString());
        CheckBox checkBox2 = z3Var.f221145m;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("checkbox");
            throw null;
        }
        if (checkBox2.isChecked()) {
            Continuation continuation = z3Var.f221149q;
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl((ge4.h) z3Var.f221134b.f237823d.get(z3Var.f221148p)));
            }
            z3Var.f221149q = null;
            z3Var.f221135c.o();
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(z3Var.f221133a, R.anim.y);
        View view2 = z3Var.f221144l;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("agreement_layout");
            throw null;
        }
        view2.startAnimation(animationLoadAnimation);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel$bindAction$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
